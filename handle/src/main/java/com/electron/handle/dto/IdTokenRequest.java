package com.electron.handle.dto;

import lombok.Builder;

@Builder
public record IdTokenRequest(
        String idTokenRequest,
        String deviceId
) {
}
