package com.electron.handle.service.command.micro;

import com.electron.api.dto.UserData;
import com.electron.domain.User;

public interface CreateUserCommand {

    User createUser(UserData userData);
}
