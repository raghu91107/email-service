package com.learning.email.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.learning.email.dto.EmailMessage;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class EmailConsumer {

    private static final Logger log =
            LoggerFactory.getLogger(EmailConsumer.class);

    private final ObjectMapper objectMapper;

    public EmailConsumer(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @JmsListener(destination = "${app.jms.email-queue}")
    public void consume(String payload) {

        try {

            EmailMessage message =
                    objectMapper.readValue(
                            payload, EmailMessage.class);

            log.info(
                    "JMS message consumed successfully. " +
                            "RequestId={}, Recipient={}, Subject={}",
                    message.requestId(),
                    message.recipient(),
                    message.subject()
            );

            // Phase 2:
            // Invoke SMTP email service here.

        } catch (Exception ex) {

            log.error("Failed to process JMS message", ex);

            throw new IllegalStateException(
                    "JMS message processing failed", ex);
        }
    }
}