package com.electron.api.dto;

import lombok.Builder;

@Builder
public record AuthenticationMe(
        boolean authResult,
        String authUserEmail
){
}
