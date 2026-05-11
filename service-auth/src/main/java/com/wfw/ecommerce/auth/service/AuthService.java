package com.wfw.ecommerce.auth.service;

import com.wfw.ecommerce.auth.dto.LoginRequest;
import com.wfw.ecommerce.auth.dto.LoginResponse;
import com.wfw.ecommerce.auth.dto.RegisterRequest;
import com.wfw.ecommerce.auth.dto.UserInfo;

public interface AuthService {

    UserInfo register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    UserInfo getUserInfo(Long userId);
}
