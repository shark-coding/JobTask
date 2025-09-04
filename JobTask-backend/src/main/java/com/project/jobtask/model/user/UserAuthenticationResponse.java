package com.project.jobtask.model.user;

public record UserAuthenticationResponse(
        String accessToken,
        String name) {
}
