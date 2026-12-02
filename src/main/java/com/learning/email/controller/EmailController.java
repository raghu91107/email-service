package com.learning.email.controller;

import com.learning.email.dto.EmailMessage;
import com.learning.email.dto.EmailRequest;
import com.learning.email.dto.EmailResponse;
import com.learning.email.producer.EmailProducer;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/email")
public class EmailController {

    private final EmailProducer emailProducer;

    public EmailController(EmailProducer emailProducer) {
        this.emailProducer = emailProducer;
    }

    @PostMapping("/send")
    public ResponseEntity<EmailResponse> sendEmail(
            @Valid @RequestBody EmailRequest request) {

        String requestId = UUID.randomUUID().toString();

        EmailMessage message = new EmailMessage(
                requestId,
                request.recipient(),
                request.subject(),
                request.body(),
                LocalDateTime.now()
        );

        emailProducer.publish(message);

        EmailResponse response = new EmailResponse(
                requestId,
                "Email request accepted for processing"
        );

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(response);
    }
}