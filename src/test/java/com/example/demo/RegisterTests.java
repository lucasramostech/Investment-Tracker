package com.example.demo;

// Imports
import org.junit.jupiter.api.Test;
import com.example.demo.Services.Auth.RegisterAutentication;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Classe de testes para validação de email e senha
public class RegisterTests {

    // Função que valida email e testa
    @Test
    public void testEmailisValid() {
        RegisterAutentication registerAutentication = new RegisterAutentication();
        assertTrue(registerAutentication.emailValido("lucaslgm@gmail.com"));
        assertTrue(registerAutentication.emailValido("nome.sobrenome+teste@exemplo.com"));
        assertTrue(registerAutentication.emailValido("usuario@exemplo.com.br"));
        assertFalse(registerAutentication.emailValido("lucaslgm@gmail"));
        assertFalse(registerAutentication.emailValido("lucaslgm.com"));
        assertFalse(registerAutentication.emailValido("usuario@"));
        assertFalse(registerAutentication.emailValido("@exemplo.com"));
        assertFalse(registerAutentication.emailValido("usu ario@exemplo.com"));
        assertFalse(registerAutentication.emailValido("usuario@@exemplo.com"));
        assertFalse(registerAutentication.emailValido(""));
        assertFalse(registerAutentication.emailValido(null));
    }

    // Função que valida senha e testa
    @Test
    public void testSenhaisValid() {
        RegisterAutentication registerAutentication = new RegisterAutentication();
        assertTrue(registerAutentication.senhaValida("Senha123!"));
        assertTrue(registerAutentication.senhaValida("Abcdef1!"));
        assertFalse(registerAutentication.senhaValida("senha123"));
        assertFalse(registerAutentication.senhaValida("senha123!"));
        assertFalse(registerAutentication.senhaValida("SENHA123!"));
        assertFalse(registerAutentication.senhaValida("Senha123"));
        assertFalse(registerAutentication.senhaValida("Senha!!!"));
        assertFalse(registerAutentication.senhaValida("Ab1!"));
        assertFalse(registerAutentication.senhaValida("Abcde1!"));
        assertFalse(registerAutentication.senhaValida(""));
        assertFalse(registerAutentication.senhaValida(null));
    }
}
