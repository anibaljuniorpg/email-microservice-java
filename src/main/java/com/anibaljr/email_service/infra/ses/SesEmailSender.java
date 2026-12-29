package com.anibaljr.email_service.infra.ses;

import com.amazonaws.services.simpleemail.AmazonSimpleEmailService;
import com.amazonaws.services.simpleemail.model.*;
import com.anibaljr.email_service.adapters.EmailSenderGateway;
import com.anibaljr.email_service.core.exceptions.EmailServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SesEmailSender implements EmailSenderGateway {
    private final AmazonSimpleEmailService amazonSimplesEmailService;
    private final String remetente;

    @Autowired
    public SesEmailSender(AmazonSimpleEmailService amazonSimplesEmailService, @Value("${app.email.from}") String remetente){
        this.amazonSimplesEmailService = amazonSimplesEmailService;
        this.remetente = remetente;
    }
    @Override
    public void sendEmail(String email, String subject, String body) {
        SendEmailRequest request = new SendEmailRequest()
                .withSource(remetente)
                .withDestination(new Destination().withToAddresses(email))
                .withMessage(new Message()
                        .withSubject(new Content(subject))
                        .withBody(new Body().withText(new Content(body)))
                );
        try {
           this.amazonSimplesEmailService.sendEmail(request);
        } catch (AmazonSimpleEmailServiceException e) {
            throw new EmailServiceException("Failure while sending email", e);
        }
    }
}
