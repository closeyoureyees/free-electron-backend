package com.electron.handle.dto;

import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder
public record MessageResponseShort(
        UUID id,
        String content,
        UUID userId,
        Instant createdAt
) {
}
