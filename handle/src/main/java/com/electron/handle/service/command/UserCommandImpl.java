package com.electron.handle.service.command;

import com.electron.api.dto.UserData;
import com.electron.domain.User;
import com.electron.handle.service.command.micro.CreateUserCommand;
import com.electron.handle.service.step.UserStepManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class UserCommandImpl implements UserCommand {

    private final UserStepManager userStepManager;

    private final CreateUserCommand createUserCommand;

    @Override
    public User createUser(UserData userData) {
        User user = createUserCommand.createUser(userData);
        return user;
    }

    /*@Override
    public Optional<User> findOrCreateUser(User user) {
        String email = user.getEmail().email();
        Optional<UserEntity> optionalUserEntity = repository.findByEmail(email);
        return list.stream()
                .filter(e -> optionalUserEntity.isPresent())
                .map(e -> e.execute(user, optionalUserEntity))
                .findFirst();
    }*/

    /*@Override
    public User createUser(GoogleIdToken.Payload idTokenPayload) {
        String email = idTokenPayload.getEmail();
        idTokenPayload.get("given_name");
        idTokenPayload.get("family_name");
        return User.create(UUID.randomUUID(),
                idTokenPayload.get("given_name"),
                idTokenPayload.get("family_name"),
                NULL.nullable(), NULL.nullable(), email, NULL.nullable()
        );
    }

    @Override
    public Optional<UserResponse> findOrCreateUser(User user) {
        String email = user.getEmail().email();
        Optional<UserEntity> optionalUserEntity = repository.findByEmail(email);
        return list.stream()
                .filter(e -> optionalUserEntity.isPresent())
                .map(e -> e.execute(user, optionalUserEntity))
                .findFirst();
    }*/
}
