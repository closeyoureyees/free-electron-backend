package com.electron.handle.service.step;

import com.electron.domain.User;
import com.electron.handle.entity.UserEntity;
import lombok.Builder;

import java.util.Optional;

@Builder
record UserStepContext(
        User user,
        Optional<UserEntity> userEntity
) {
}
