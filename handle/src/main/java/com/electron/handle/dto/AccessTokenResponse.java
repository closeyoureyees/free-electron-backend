package com.electron.handle.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;

@Builder
public record AccessTokenResponse(
        @JsonInclude(value = JsonInclude.Include.NON_NULL)
        String accessToken,

        @JsonInclude(value = JsonInclude.Include.NON_NULL)
        long accessExpiresInSec
) {
}
