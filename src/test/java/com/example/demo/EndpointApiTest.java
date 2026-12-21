package com.example.demo;

// Imports
import org.junit.jupiter.api.Test;
import com.example.demo.Services.Auth.RegisterService;
import com.example.demo.Controllers.PortController;
import com.example.demo.DTO.RegisterRequest;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

// Classe que testa o endpoint da APi
@ExtendWith(MockitoExtension.class)
public class EndpointApiTest {

    // Criação do microservidor
    @Mock
    private RegisterService registerService;

    private MockMvc mockMvc;

    // Subir o microServidor antes de cada teste (just once)
    @BeforeEach
    public void setup() {
        PortController portController = new PortController(registerService);
        mockMvc = MockMvcBuilders.standaloneSetup(portController).build();
    }
  
    // JSOn para teste do endpoint
    private final String validRequestJson = """
        {
          "username": "test@example.com",
          "password": "password123",
          "confirmPassword": "password123"
        }
        """;

    // Request HTTP para o endpoint
    @Test
    public void testRegisterEndpointCodigo201() throws Exception {
    mockMvc.perform(post("/register")
                .contentType("application/json")
                .content(validRequestJson))
                .andExpect(status().isCreated())
                .andExpect(content().string("Usuário criado"));

    // Verificar controller
        verify(registerService, times(1)).register(any(RegisterRequest.class));
    }

    

    


    
}
