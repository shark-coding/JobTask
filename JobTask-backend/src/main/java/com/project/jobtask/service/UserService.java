package com.project.jobtask.service;

import com.project.jobtask.exception.user.UserAlreadyExistsException;
import com.project.jobtask.exception.user.UserNotFoundException;
import com.project.jobtask.model.entity.UserEntity;
import com.project.jobtask.model.user.User;
import com.project.jobtask.model.user.UserAuthenticationResponse;
import com.project.jobtask.model.user.UserLoginRequestBody;
import com.project.jobtask.model.user.UserSignUpRequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.project.jobtask.repository.UserEntityRepository;

import java.util.concurrent.TimeUnit;

@Service
public class UserService {
    @Autowired private UserEntityRepository userEntityRepository;
    @Autowired private BCryptPasswordEncoder passwordEncoder;
    @Autowired private JwtService jwtService;
    @Autowired private RedisTemplate<String, String> redisTemplate;

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return getUserEntityByUsername(username);
    }

    public UserEntity getUserEntityByUsername(String username) {
        return userEntityRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Username " + username + " not found"));
    }

    // 회원가입
    public User signUp(UserSignUpRequestBody userSignUpRequestBody) {
        userEntityRepository
                .findByUsername(userSignUpRequestBody.username())
                .ifPresent(userEntity -> {
                    throw new UserAlreadyExistsException();
                });

        UserEntity userEntity = userEntityRepository.save(
                UserEntity.of(
                        userSignUpRequestBody.username(),
                        passwordEncoder.encode(userSignUpRequestBody.password()),
                        userSignUpRequestBody.name()
                ));
        return User.from(userEntity);
    }

    // 로그인(인증)
    public UserAuthenticationResponse authenticate(UserLoginRequestBody userLoginRequestBody) {
        var userEntity = getUserEntityByUsername(userLoginRequestBody.username());

        if (passwordEncoder.matches(userLoginRequestBody.password(), userEntity.getPassword())) {
            var accessToken = jwtService.generateAccessToken(userEntity);
            return new UserAuthenticationResponse(accessToken, userEntity.getName());
        } else {
            throw new UserNotFoundException();
        }
    }

    // 로그아웃
    public void logout(String accessToken) {
        Long remainingExpiration = jwtService.getRemainingExpiration(accessToken);

        if (remainingExpiration > 0) {
            redisTemplate.opsForValue().set(
                    "logout: "+ accessToken,
                    "logout",
                    remainingExpiration,
                    TimeUnit.MILLISECONDS
            );
        }
    }

    public boolean isTokenBlacklisted(String accessToken) {
        return redisTemplate.hasKey("logout: " + accessToken);
    }
}
