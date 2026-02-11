package com.electron.handle.service.step;

import com.electron.domain.User;
import com.electron.handle.dto.UserResponse;
import com.electron.handle.entity.UserEntity;

import java.util.Optional;

public interface UserStepManager {
    Optional<UserResponse> execute(User user, Optional<UserEntity> userEntity);
}
