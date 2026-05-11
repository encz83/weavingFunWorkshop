package com.wfw.ecommerce.auth.web;

import com.wfw.ecommerce.auth.dto.LoginRequest;
import com.wfw.ecommerce.auth.dto.LoginResponse;
import com.wfw.ecommerce.auth.dto.RegisterRequest;
import com.wfw.ecommerce.auth.dto.UserInfo;
import com.wfw.ecommerce.auth.service.AuthService;
import com.wfw.ecommerce.common.dto.ApiResponse;
import com.wfw.ecommerce.common.exception.BusinessException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ApiResponse<UserInfo> register(@Valid @RequestBody RegisterRequest request) {
        return ApiResponse.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.ok(authService.login(request));
    }

    /**
     * 获取当前登录用户信息。
     * 网关已校验 JWT 并把用户 ID 写到 X-User-Id 请求头中。
     */
    @GetMapping("/me")
    public ApiResponse<UserInfo> me(@RequestHeader(value = "X-User-Id", required = false) Long userId) {
        if (userId == null) {
            throw new BusinessException(401, "未登录");
        }
        return ApiResponse.ok(authService.getUserInfo(userId));
    }
}
