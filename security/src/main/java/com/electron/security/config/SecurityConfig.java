package com.electron.security.config;

import com.electron.api.dto.UserData;
import com.electron.security.client.UserClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.client.RestClient;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j
@Configuration
@RequiredArgsConstructor
class SecurityConfig {

    @Bean
    WebClient securityWebClient() {
        return WebClient.builder().defaultStatusHandler(status -> status.value() != 404, response ->
                Mono.error(new RuntimeException("Client Error: " + response.statusCode()))).build();
    }

    @Bean
    RestClient securityRestClient() {
        return RestClient.create();
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity,
                                            @Value("${com.electron.security.redirect-after-success-login-uri}")
                                            String redirectUri) {
        return httpSecurity
                .cors(AbstractHttpConfigurer::disable)
                .csrf(AbstractHttpConfigurer::disable)
                .oauth2Login(o -> o.defaultSuccessUrl(redirectUri, Boolean.TRUE))
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                )
                .build();
    }

    @Bean
    WebSecurityCustomizer webSecurityCustomizer() {
        return (web) -> web.ignoring().requestMatchers("/private/**").and();
    }

    @Bean
    OAuth2UserService<OidcUserRequest, OidcUser> oauth2UserService(UserClient userClient) {
        return request -> {
            OidcUser oidcUser = new OidcUserService().loadUser(request);

            String email = oidcUser.getEmail();

            Optional<UserData> user = userClient.findUserByEmail(email);

            this.loggedInfoOrCreateUser(user, userClient, email);

            Set<GrantedAuthority> authorities = Stream.builder().build()
                    .map(r -> new SimpleGrantedAuthority("default_role"))
                    .collect(Collectors.toSet());

            return new DefaultOidcUser(authorities, oidcUser.getIdToken());
        };
    }

    protected void loggedInfoOrCreateUser(Optional<UserData> user,
                                          UserClient userClient,
                                          String email) {
        user.ifPresentOrElse(
                exist -> log.debug("Google user with e-mail {} exist ", exist.getEmail()),
                () -> {
                    UserData userForCreate = UserData.builder().email(email).build();
                    Optional<UserData> userData = userClient.create(userForCreate);
                }
        );
    }
}
