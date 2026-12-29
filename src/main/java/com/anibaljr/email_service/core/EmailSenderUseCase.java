package com.anibaljr.email_service.core;

//Representa a logica de negocicios da aplicação
public interface EmailSenderUseCase {
    void sendEmail(String email, String subject, String body);
}
