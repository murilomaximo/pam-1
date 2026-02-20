import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.*;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Servidor HTTP simples para servir arquivos estáticos a partir de um diretório.
 * Uso: java SimpleHttpFileServer <pasta_base> <porta>
 */
public class SimpleHttpFileServer {
    public static void main(String[] args) throws Exception {
        String base = args.length > 0 ? args[0] : "public";
        int port = args.length > 1 ? Integer.parseInt(args[1]) : 8000;

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        System.out.println("Servindo " + base + " na porta " + port);
        server.createContext("/", new StaticHandler(base));
        server.setExecutor(null);
        server.start();
    }

    static class StaticHandler implements HttpHandler {
        private final Path baseDir;

        StaticHandler(String base) {
            this.baseDir = Path.of(base).toAbsolutePath().normalize();
        }

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String requestPath = exchange.getRequestURI().getPath();
            if(requestPath.equals("/")) requestPath = "/index.html";
            Path resolved = baseDir.resolve(requestPath.substring(1)).normalize();
            if(!resolved.startsWith(baseDir) || !Files.exists(resolved) || Files.isDirectory(resolved)){
                // 404
                String notFound = "404 - Not Found";
                exchange.sendResponseHeaders(404, notFound.length());
                try (OutputStream os = exchange.getResponseBody()){
                    os.write(notFound.getBytes());
                }
                return;
            }

            String contentType = Files.probeContentType(resolved);
            if(contentType == null) contentType = guessContentType(resolved.toString());

            Headers h = exchange.getResponseHeaders();
            h.set("Content-Type", contentType);
            long len = Files.size(resolved);
            exchange.sendResponseHeaders(200, len);
            try (OutputStream os = exchange.getResponseBody(); InputStream is = Files.newInputStream(resolved)){
                is.transferTo(os);
            }
        }

        private String guessContentType(String name){
            if(name.endsWith(".js")) return "application/javascript; charset=utf-8";
            if(name.endsWith(".css")) return "text/css; charset=utf-8";
            if(name.endsWith(".html")) return "text/html; charset=utf-8";
            if(name.endsWith(".png")) return "image/png";
            if(name.endsWith(".jpg") || name.endsWith(".jpeg")) return "image/jpeg";
            if(name.endsWith(".svg")) return "image/svg+xml";
            return "application/octet-stream";
        }
    }
}
