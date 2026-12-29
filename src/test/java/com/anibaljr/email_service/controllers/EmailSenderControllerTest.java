package com.anibaljr.email_service.controllers;

import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.anibaljr.email_service.application.EmailSenderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(EmailSenderController.class)
class EmailSenderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmailSenderService emailSenderService;

    @Test
    void recebeOPedidoDoServicoDeEventos() throws Exception {
        mockMvc.perform(post("/api/email/send")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"email": "pessoa@example.com", "subject": "Assunto", "body": "Mensagem"}
                                """))
                .andExpect(status().isOk());

        verify(emailSenderService).sendEmail("pessoa@example.com", "Assunto", "Mensagem");
    }
}
