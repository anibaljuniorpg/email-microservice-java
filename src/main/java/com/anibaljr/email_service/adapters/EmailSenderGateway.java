package com.anibaljr.email_service.adapters;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

// Representa um contrato para nossa aplicação interaja mos serviços de fora.
@Component
public interface EmailSenderGateway {
    void  sendEmail(String email, String subject, String body);
}
