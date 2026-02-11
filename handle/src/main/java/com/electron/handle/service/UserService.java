package com.electron.handle.service;

import com.electron.api.dto.AuthenticationMe;
import com.electron.api.dto.UserData;
import com.electron.handle.entity.UserEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;

import java.util.Optional;
import java.util.UUID;

public interface UserService {

    Optional<UserData> create(UserData userData);

    Optional<UserData> findByEmail(String email);

    Optional<UserEntity> findUserByIdAndReturnEntity(UUID userId);

    Optional<AuthenticationMe> authenticatedUser(OidcUser authenticationUser);
}
