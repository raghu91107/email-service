package com.learning.email.dto;

public record EmailResponse(
        String requestId,
        String message
) {
}