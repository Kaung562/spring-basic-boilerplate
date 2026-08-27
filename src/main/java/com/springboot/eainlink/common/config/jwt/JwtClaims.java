package com.springboot.eainlink.common.config.jwt;

import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Getter
@Builder
public class JwtClaims {
    private String id;
    private String phone;
    private String userType;
    private String mail;
    private String role;
}
