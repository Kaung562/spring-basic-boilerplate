package com.springboot.eainlink.common.config.jwt;

import com.springboot.eainlink.user.model.Account;
import com.springboot.eainlink.user.model.User;
import org.springframework.stereotype.Component;

@Component
public class JwtClaimsMapper {
    public JwtClaims toClaims(User user, Account account) {

        return JwtClaims.builder()
                .id(user.getId().toString())
                .phone(user.getPhoneNumber())
                .mail(user.getEmail())
                .userType("USER")
                .role(account.getUserAccountRole().name())
                .build();
    }
}
