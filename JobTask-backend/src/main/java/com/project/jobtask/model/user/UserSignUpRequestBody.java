package com.project.jobtask.model.user;

public record UserSignUpRequestBody(
        String username,
        String password,
        String name
) {
}
