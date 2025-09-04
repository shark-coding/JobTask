package com.project.jobtask.controller;

import com.project.jobtask.model.user.User;
import com.project.jobtask.model.user.UserAuthenticationResponse;
import com.project.jobtask.model.user.UserLoginRequestBody;
import com.project.jobtask.model.user.UserSignUpRequestBody;
import com.project.jobtask.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired private UserService userService;

    @PostMapping
    public ResponseEntity<User> signUp(
            @Valid @RequestBody UserSignUpRequestBody userSignUpRequestBody){
        User user = userService.signUp(userSignUpRequestBody);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/authenticate")
    public ResponseEntity<UserAuthenticationResponse> authenticate(
            @Valid @RequestBody UserLoginRequestBody userLoginRequestBody) {
        UserAuthenticationResponse response = userService.authenticate(userLoginRequestBody);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authorization) {
        String BEARER = "Bearer ";
        String accessToken = authorization.substring(BEARER.length());
        userService.logout(accessToken);
        return ResponseEntity.ok().build();
    }
}
