package com.learning.email.dto;

import java.time.LocalDateTime;

public record EmailMessage(
        String requestId,
        String recipient,
        String subject,
        String body,
        LocalDateTime createdAt
) {
}