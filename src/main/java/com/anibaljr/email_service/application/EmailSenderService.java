package com.anibaljr.email_service.application;

import com.anibaljr.email_service.adapters.EmailSenderGateway;
import com.anibaljr.email_service.core.EmailSenderUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmailSenderService implements EmailSenderUseCase {
    @Autowired
    private EmailSenderGateway emailsenderGateway;

    @Override
    public void sendEmail(String email, String subject, String body) {
        emailsenderGateway.sendEmail(email, subject, body);
    }
}
