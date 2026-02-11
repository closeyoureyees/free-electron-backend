package com.electron.handle.service.step;

import lombok.Builder;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;

@Builder
record UserAuthenticationContext(
        OidcUser authenticationUser
) {
}
