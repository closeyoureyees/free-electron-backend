package com.electron.handle.service.step;

import com.electron.api.dto.AuthenticationMe;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
class UserAuthenticationManagerImpl implements UserAuthenticationManager {

    private final List<UserAuthenticationStep> steps;

    @Override
    public Optional<AuthenticationMe> execute(OidcUser authenticationUser) {
        UserAuthenticationContext userAuthenticationContext = UserAuthenticationContext.builder().authenticationUser(authenticationUser).build();
        Optional<AuthenticationMe> authenticationMe = steps.stream()
                .filter(e -> e.isSupported(authenticationUser))
                .map(step -> step.execute(userAuthenticationContext))
                .findFirst();
        return authenticationMe;
    }
}
