package com.project.jobtask.exception.user;

import com.project.jobtask.exception.ClientErrorException;
import org.springframework.http.HttpStatus;

public class UserNotFoundException extends ClientErrorException {
    public UserNotFoundException() {
        super(HttpStatus.NOT_FOUND, "해당 사용자가 존재하지 않습니다.");
    }

    public UserNotFoundException(String username) {
        super(HttpStatus.NOT_FOUND, "ID: " + username + " 이 존재하지 않습니다.");
    }
}
