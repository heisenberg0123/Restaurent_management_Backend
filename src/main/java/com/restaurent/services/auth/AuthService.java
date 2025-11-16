package com.restaurent.services.auth;

import com.restaurent.dtos.SignupRequest;
import com.restaurent.dtos.UserDto;
import org.springframework.http.ResponseEntity;

public interface AuthService {
    UserDto createUser(SignupRequest signupRequest);
}
