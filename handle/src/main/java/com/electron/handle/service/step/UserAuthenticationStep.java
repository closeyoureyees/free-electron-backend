package com.electron.handle.service.step;

import com.electron.api.dto.AuthenticationMe;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;

interface UserAuthenticationStep {

    boolean isSupported(OidcUser authenticationUser);

    AuthenticationMe execute(UserAuthenticationContext userAuthenticationContext);
}
