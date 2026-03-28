package com.api.rest_api.service;

import com.api.rest_api.constant.LoginResponse;
import com.api.rest_api.dto.LoginRequest;

public interface AuthService {
    LoginResponse login(LoginRequest request);
}
