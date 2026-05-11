package com.wfw.ecommerce.auth.service.impl;

import com.wfw.ecommerce.auth.config.JwtProperties;
import com.wfw.ecommerce.auth.dto.LoginRequest;
import com.wfw.ecommerce.auth.dto.LoginResponse;
import com.wfw.ecommerce.auth.dto.RegisterRequest;
import com.wfw.ecommerce.auth.dto.UserInfo;
import com.wfw.ecommerce.auth.entity.User;
import com.wfw.ecommerce.auth.mapper.UserMapper;
import com.wfw.ecommerce.auth.service.AuthService;
import com.wfw.ecommerce.auth.util.JwtUtil;
import com.wfw.ecommerce.common.exception.BusinessException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final JwtProperties jwtProperties;

    public AuthServiceImpl(UserMapper userMapper,
                           PasswordEncoder passwordEncoder,
                           JwtUtil jwtUtil,
                           JwtProperties jwtProperties) {
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.jwtProperties = jwtProperties;
    }

    @Override
    @Transactional
    public UserInfo register(RegisterRequest request) {
        if (userMapper.findByUsername(request.getUsername()) != null) {
            throw new BusinessException(409, "用户名已存在");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setNickname(request.getNickname() == null ? request.getUsername() : request.getNickname());
        user.setStatus(1);
        userMapper.insert(user);
        return new UserInfo(user.getId(), user.getUsername(), user.getNickname(), user.getStatus());
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        User user = userMapper.findByUsername(request.getUsername());
        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException(401, "用户名或密码错误");
        }
        if (user.getStatus() != null && user.getStatus() != 1) {
            throw new BusinessException(403, "账号已禁用");
        }
        String token = jwtUtil.generateToken(user.getId(), user.getUsername());
        return new LoginResponse(token, jwtProperties.getExpireSeconds(),
                user.getId(), user.getUsername(), user.getNickname());
    }

    @Override
    public UserInfo getUserInfo(Long userId) {
        User user = userMapper.findById(userId);
        if (user == null) {
            throw new BusinessException(404, "用户不存在");
        }
        return new UserInfo(user.getId(), user.getUsername(), user.getNickname(), user.getStatus());
    }
}
