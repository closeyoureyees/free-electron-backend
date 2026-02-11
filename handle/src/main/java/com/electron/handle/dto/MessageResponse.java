package com.electron.handle.dto;

import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder
public record MessageResponse(
        UUID id,
        String content,
        UUID userId,
        Instant createdAt,
        ChatResponseShort chat
) {
}
