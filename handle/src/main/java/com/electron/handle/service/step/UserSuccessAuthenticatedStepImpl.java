package com.electron.handle.service.step;

import com.electron.api.dto.AuthenticationMe;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class UserSuccessAuthenticatedStepImpl implements UserAuthenticationStep {
    @Override
    public boolean isSupported(OidcUser authenticationUser) {
        return authenticationUser != null;
    }

    @Override
    public AuthenticationMe execute(UserAuthenticationContext userAuthenticationContext) {
        OidcUser authentication = userAuthenticationContext.authenticationUser();
        String authUserName = authentication.getEmail();
        return AuthenticationMe
                .builder()
                .authResult(Boolean.TRUE)
                .authUserEmail(authUserName)
                .build();
    }
}
