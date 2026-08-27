package com.springboot.eainlink.common.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.jwt")
public record JwtProperties(
        String secretKey,
        Long accessTokenTime,
        Long refreshTokenTime
) {
}
