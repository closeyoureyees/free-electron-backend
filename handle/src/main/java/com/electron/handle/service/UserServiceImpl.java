package com.electron.handle.service;

import com.electron.api.dto.AuthenticationMe;
import com.electron.api.dto.UserData;
import com.electron.domain.User;
import com.electron.handle.entity.UserEntity;
import com.electron.handle.mapper.UserMapper;
import com.electron.handle.repository.adapter.UserRepository;
import com.electron.handle.service.command.UserCommand;
import com.electron.handle.service.step.UserAuthenticationManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
class UserServiceImpl implements UserService {

    private final UserCommand userCommand;

    private final UserMapper userMapper;

    private final UserRepository repository;

    private final UserAuthenticationManager userAuthenticationManager;

    @Override
    public Optional<UserData> create(UserData userData) {
        User user = userCommand.createUser(userData);
        UserEntity userEntity = userMapper.toUserEntity(user);
        userEntity = repository.save(userEntity);
        return Optional.ofNullable(userMapper.toUserData(userEntity));
    }

    @Override
    public Optional<UserData> findByEmail(String email) {
        log.info("{}", email);
        Optional<UserEntity> userEntity = repository.findByEmail(email);
        return userEntity.map(userMapper::toUserData);
    }

    @Override
    public Optional<UserEntity> findUserByIdAndReturnEntity(UUID userId) {
        return repository.findById(userId);
    }

    @Override
    public Optional<AuthenticationMe> authenticatedUser(OidcUser authenticationUser) {
        Optional<AuthenticationMe> authenticationMe = userAuthenticationManager.execute(authenticationUser);
        return authenticationMe;
    }
}
