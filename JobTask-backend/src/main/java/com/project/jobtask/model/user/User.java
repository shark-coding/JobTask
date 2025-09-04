package com.project.jobtask.model.user;

import com.project.jobtask.model.entity.UserEntity;

public record User(
        Long userId,
        String username,
        String name) {
    public static User from(UserEntity userEntity) {
        return new User(
                userEntity.getUserId(),
                userEntity.getUsername(),
                userEntity.getName());
    }

}
