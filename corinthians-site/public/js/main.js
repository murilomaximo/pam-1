// Código JS para interações simples do site
document.addEventListener('DOMContentLoaded', function(){
  // Validação do formulário bootstrap-style
  const form = document.getElementById('contactForm');
  if(form){
    form.addEventListener('submit', function(e){
      e.preventDefault();
      if(!form.checkValidity()){
        form.classList.add('was-validated');
        return;
      }
      // Exemplo: mostrar mensagem de sucesso localmente
      const nome = document.getElementById('nome').value;
      const mensagem = document.getElementById('mensagem').value;
      const email = document.getElementById('email').value;
      // Aqui você poderia enviar via fetch para um backend
      alert('Obrigado, '+nome+'! Sua mensagem foi recebida.');
      form.reset();
      form.classList.remove('was-validated');
    });
  }
});
