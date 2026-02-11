package com.electron.handle.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record UserResponse(
        UUID id,
        String name,
        String surname,
        String bio,
        String nickname,
        String email,
        String numberPhone
) {
}
