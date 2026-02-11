package com.electron.security.client;

import com.electron.api.dto.UserData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.DefaultResponseErrorHandler;
import org.springframework.web.client.RestClient;
import org.springframework.web.reactive.function.client.WebClient;

import java.io.IOException;
import java.net.URI;
import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
class UserClientImpl implements UserClient {

    @Qualifier("securityWebClient")
    private final WebClient webClient;

    @Qualifier("securityRestClient")
    private final RestClient restClient;

    @Value("${com.electron.security.find-uri}")
    private final String findUri;

    @Value("${com.electron.security.create-uri}")
    private final String createUri;

    /*@Override
    public Optional<ResponseEntity<UserData>> findUserByEmail(String emailUser) {
        ResponseEntity<UserData> responseEntity = webClient.get()
                .uri(findUri, emailUser)
                .retrieve()
                .toEntity(UserData.class)
                .block();
        return Optional.ofNullable(responseEntity);
    }*/

    @Override
    public Optional<UserData> findUserByEmail(String emailUser) {
        UserData userData = restClient.get()
                .uri(findUri, emailUser)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .retrieve()
                .onStatus(new DefaultResponseErrorHandler() {
                              @Override
                              public void handleError(URI url, HttpMethod method, ClientHttpResponse response) throws
                                      IOException {
                                  if (response.getStatusCode().value() != HttpStatus.NOT_FOUND.value()) {
                                      throw new RuntimeException("Error GET user find in Spring Security module");
                                  }
                              }
                          }
                )
                .body(UserData.class);
        return Optional.ofNullable(userData);
    }

    @Override
    public Optional<UserData> create(UserData userForCreate) {
        UserData userData = restClient.post()
                .uri(createUri)
                .body(userForCreate)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .retrieve()
                .onStatus(new DefaultResponseErrorHandler() {
                              @Override
                              public void handleError(URI url, HttpMethod method, ClientHttpResponse response) throws
                                      IOException {
                                  if (response.getStatusCode().value() != HttpStatus.BAD_REQUEST.value()) {
                                      throw new RuntimeException(
                                              "Error POST user " + userForCreate.getEmail() + " processing");
                                  }
                              }
                          }
                )
                .body(UserData.class);
        return Optional.ofNullable(userData);
    }
}
