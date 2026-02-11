package com.electron.handle.dto;

import lombok.Builder;

@Builder
public record JwtResponse(
        String jwt
) {
}
