package com.electron.security.client;

import com.electron.api.dto.UserData;

import java.util.Optional;

public interface UserClient {

    Optional<UserData> findUserByEmail(String emailUser);

    Optional<UserData> create(UserData userForCreate);
}
