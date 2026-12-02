package com.learning.email.producer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.learning.email.dto.EmailMessage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class EmailProducer {

    private final JmsTemplate jmsTemplate;
    private final ObjectMapper objectMapper;

    @Value("${app.jms.email-queue}")
    private String emailQueue;

    public EmailProducer(
            JmsTemplate jmsTemplate,
            ObjectMapper objectMapper) {

        this.jmsTemplate = jmsTemplate;
        this.objectMapper = objectMapper;
    }

    public void publish(EmailMessage message) {

        try {
            String payload =
                    objectMapper.writeValueAsString(message);

            jmsTemplate.convertAndSend(emailQueue, payload);

            System.out.println(
                    "Message published to JMS queue: "
                            + message.requestId());

        } catch (JsonProcessingException ex) {

            throw new IllegalStateException(
                    "Unable to serialize email message", ex);
        }
    }
}