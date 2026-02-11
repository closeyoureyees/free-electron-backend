package com.electron.handle.dto;

import lombok.Builder;

import java.time.Instant;

@Builder
public record ChatResponseShort(
        Long id,
        String type,
        Instant createdAt,
        Instant lastMessageAt
) {
}
