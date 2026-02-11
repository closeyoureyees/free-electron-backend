package com.electron.handle.service.step;

import com.electron.api.dto.AuthenticationMe;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;

import java.util.Optional;

public interface UserAuthenticationManager {

    Optional<AuthenticationMe> execute(OidcUser authenticationUser);
}
