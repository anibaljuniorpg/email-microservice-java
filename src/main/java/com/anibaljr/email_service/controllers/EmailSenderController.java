package com.anibaljr.email_service.controllers;

import com.anibaljr.email_service.application.EmailSenderService;
import com.anibaljr.email_service.core.EmailRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/email")
public class EmailSenderController {
    @Autowired
    private EmailSenderService emailSenderService;

    @PostMapping("/send")
    public ResponseEntity<String> sendEmail(@RequestBody EmailRequestDTO data) {
        emailSenderService.sendEmail(data.email(),  data.subject(), data.body());
        return  ResponseEntity.ok().body("Email sent");
    }
}
