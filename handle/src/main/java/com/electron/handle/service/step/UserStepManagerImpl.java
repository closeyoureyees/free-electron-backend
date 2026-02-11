package com.electron.handle.service.step;

import com.electron.domain.User;
import com.electron.handle.dto.UserResponse;
import com.electron.handle.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
class UserStepManagerImpl implements UserStepManager {

    private final List<UserStep> userSteps;

    @Override
    public Optional<UserResponse> execute(User user, Optional<UserEntity> userEntity) {
        UserStepContext context = UserStepContext.builder().user(user).userEntity(userEntity).build();
        return userSteps.stream()
                .filter(step -> step.isSupported(userEntity.isPresent()))
                .map(element -> element.execute(context))
                .findFirst();
    }
}
