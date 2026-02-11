package com.electron.handle.service.command;

import com.electron.api.dto.UserData;
import com.electron.domain.User;

public interface UserCommand {

    User createUser(UserData userData);

    /*Optional<User> findOrCreateUser(User user);*/

    /*User createUser(GoogleIdToken.Payload idTokenPayload);

    Optional<UserResponse> findOrCreateUser(User user);*/
}
