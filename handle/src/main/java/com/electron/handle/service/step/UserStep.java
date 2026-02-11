package com.electron.handle.service.step;

import com.electron.handle.dto.UserResponse;

interface UserStep {

    boolean isSupported(boolean supportedStep);

    UserResponse execute(UserStepContext userStepContext);
}
