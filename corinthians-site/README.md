# Site Corinthians - Projeto Responsivo

Este projeto contém um site estático responsivo sobre o Corinthians e um servidor Java simples para servir os arquivos estáticos localmente.

Estrutura:
- `public/` - arquivos do frontend (HTML, CSS, JS, assets)
- `java-server/` - servidor Java simples (`SimpleHttpFileServer.java`) que serve a pasta `public/`

Como usar:

1. Abrir o site diretamente (arquivo estático):

```bash
# Abra `public/index.html` no navegador (duplo clique ou `file://`)
```

2. Rodar o servidor Java (requer JDK instalado):

```bash
cd corinthians-site/java-server
javac SimpleHttpFileServer.java
java SimpleHttpFileServer ../public 8000
# Depois abra http://localhost:8000 no navegador
```

3. Se preferir usar outro servidor estático (npm, python, etc.), sirva a pasta `public/`.

Observações:
- O site usa Bootstrap via CDN e JavaScript para interatividade simples.
- Se quiser, posso transformar o servidor Java em um projeto Maven/Spring Boot.
