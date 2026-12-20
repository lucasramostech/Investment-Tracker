package com.example.demo;

// Imports
import org.junit.jupiter.api.Test;
import com.example.demo.Services.Auth.RegisterAutentication;


// Classe de testes para validação de email e senha
public class RegisterTests {

   // Função que valida email e testa
   @Test
   public void testEmailisValid() {
        RegisterAutentication registerAutentication = new RegisterAutentication();
        assert registerAutentication.emailValido("lucaslgm@gmail.com");
        assert registerAutentication.emailValido("nome.sobrenome+teste@exemplo.com");
        assert registerAutentication.emailValido("usuario@exemplo.com.br");
        assert !registerAutentication.emailValido("lucaslgm@gmail");
        assert !registerAutentication.emailValido("lucaslgm.com");
        assert !registerAutentication.emailValido("usuario@");
        assert !registerAutentication.emailValido("");
        assert !registerAutentication.emailValido(null);
   }

    // Função que valida senha e testa

    @Test
    public void testSenhaisValid() {
        RegisterAutentication registerAutentication = new RegisterAutentication();
        assert registerAutentication.senhaValida("Senha123!");
        assert registerAutentication.senhaValida("Abcdef1!");
        assert !registerAutentication.senhaValida("senha123");
        assert !registerAutentication.senhaValida("senha123!");
        assert !registerAutentication.senhaValida("Senha123");
        assert !registerAutentication.senhaValida("Senha!!!");
        assert !registerAutentication.senhaValida("Ab1!");
        assert !registerAutentication.senhaValida(null);
    }
}
