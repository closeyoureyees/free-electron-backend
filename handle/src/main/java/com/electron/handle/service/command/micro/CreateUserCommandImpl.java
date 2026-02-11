package com.electron.handle.service.command.micro;

import com.electron.api.dto.UserData;
import com.electron.domain.User;
import org.springframework.stereotype.Component;

@Component
class CreateUserCommandImpl implements CreateUserCommand {
    @Override
    public User createUser(UserData userData) {
        return User.create(userData.getId(),
                userData.getName(),
                userData.getSurname(),
                userData.getBio(), userData.getNickName(), userData.getEmail(), userData.getNumberPhone()
        );
    }
}
