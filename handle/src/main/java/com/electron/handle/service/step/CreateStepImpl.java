package com.electron.handle.service.step;

import com.electron.domain.User;
import com.electron.handle.dto.UserResponse;
import com.electron.handle.entity.UserEntity;
import com.electron.handle.mapper.UserMapper;
import com.electron.handle.repository.adapter.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class CreateStepImpl implements UserStep {

    private final UserRepository repository;

    private final UserMapper mapper;

    @Override
    public boolean isSupported(boolean supportedStep) {
        return !supportedStep;
    }

    @Override
    public UserResponse execute(UserStepContext userStepContext) {
        User user = userStepContext.user();
        UserEntity userForSave = mapper.toUserEntity(user);
        UserEntity savedUser = repository.save(userForSave);
        return mapper.toUserResponse(savedUser);
    }
}
