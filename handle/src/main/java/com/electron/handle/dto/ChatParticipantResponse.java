package com.electron.handle.dto;

import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder
public record ChatParticipantResponse(
        UUID id,
        ChatResponse chat,
        UserResponse user,
        Instant joinedAt
) {
}
