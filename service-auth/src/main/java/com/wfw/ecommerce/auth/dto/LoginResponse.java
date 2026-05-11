package com.wfw.ecommerce.auth.dto;

public record LoginResponse(String token,
                            long expireSeconds,
                            Long userId,
                            String username,
                            String nickname) {
}
