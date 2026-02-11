package com.electron.handle.dto;

import lombok.Builder;

import java.time.Instant;
import java.util.Set;

@Builder
public record ChatResponse(
        Long id,
        String type,
        Instant createdAt,
        Instant lastMessageAt,
        Set<MessageResponseShort> messages
) {
}
