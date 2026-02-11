package com.electron.handle.controller;

import com.electron.api.dto.AuthenticationMe;
import com.electron.api.dto.UserData;
import com.electron.handle.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.annotation.CurrentSecurityContext;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping
@RequiredArgsConstructor
class UserController {

    private final UserService service;

    @PostMapping(path = "${rest.internal}" + "/api/v1/user" + "/create",
            consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<UserData> create(@Valid @NotNull @RequestBody UserData userData) {
        Optional<UserData> createdUser = service.create(userData);
        return createdUser.map(ResponseEntity::ok)
                .orElse(ResponseEntity.badRequest().build());
    }

    @GetMapping(path = "${rest.internal}" + "/api/v1/user" + "/{email}",
            consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<UserData> find(@NotBlank @PathVariable String email) {
        Optional<UserData> createdUser = service.findByEmail(email);
        return createdUser.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping(path = "${rest.external}" + "/api/v1/user" + "/me")
    public ResponseEntity<AuthenticationMe> me(@AuthenticationPrincipal OidcUser authenticationUser) {
        Optional<AuthenticationMe> authenticationMe = service.authenticatedUser(authenticationUser);
        return authenticationMe
                .filter(authMe -> authMe.authUserEmail() != null)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED.value()).build());
    }
}
