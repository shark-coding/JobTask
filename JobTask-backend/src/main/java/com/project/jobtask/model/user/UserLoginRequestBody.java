package com.project.jobtask.model.user;

public record UserLoginRequestBody(
        String username,
        String password
) {
}
