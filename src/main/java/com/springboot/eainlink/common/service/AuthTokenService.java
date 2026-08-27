package com.springboot.eainlink.common.service;

import com.springboot.eainlink.common.code.CommonStateNotFoundException;
import com.springboot.eainlink.common.config.jwt.JwtClaims;
import com.springboot.eainlink.common.config.jwt.JwtTokenProvider;
import com.springboot.eainlink.common.config.properties.JwtProperties;
import com.springboot.eainlink.common.dto.auth.TokenResponseDto;
import com.springboot.eainlink.common.model.auth.RefreshToken;
import com.springboot.eainlink.common.repo.RefreshTokenRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Slf4j
@AllArgsConstructor
@Service
public class AuthTokenService {

    private final JwtTokenProvider jwtTokenProvider;
    private final JwtProperties jwtProperties;
    private final RefreshTokenRepository refreshTokenRepository;


    @Transactional
    public TokenResponseDto issueToken(JwtClaims jwtClaims){
        String accessToken = jwtTokenProvider.createAccessToken(jwtClaims);

        String refreshTokenStr = jwtTokenProvider.createRefreshTokenString();

        RefreshToken refreshToken = RefreshToken.builder()
                .principalId(jwtClaims.getId().toString())
                .principalType(jwtClaims.getUserType())
                .token(refreshTokenStr)
                .createdAt(Instant.now())
                .expiresAt(Instant.now().plus(jwtProperties.refreshTokenTime(), ChronoUnit.DAYS))
                .build();

        refreshTokenRepository.save(refreshToken);

        return TokenResponseDto.builder()
                .accessToken(accessToken)
                .refreshToken(refreshTokenStr)
                .build();
    }

    @jakarta.transaction.Transactional
    public TokenResponseDto refreshToken(String refreshTokenStr) {
        RefreshToken oldRefreshToken = refreshTokenRepository.findByToken(refreshTokenStr)
                .orElseThrow();

        if (!oldRefreshToken.isActive()) {
            if (oldRefreshToken.getRevokedAt() != null) {
                log.error("Security Alert: Token reuse detected. Revoking all tokens for user: {}", oldRefreshToken.getPrincipalId());
                refreshTokenRepository.deleteByPrincipalIdAndPrincipalType(
                        oldRefreshToken.getPrincipalId(),
                        oldRefreshToken.getPrincipalType()
                );
            }
            throw new CommonStateNotFoundException("");
        }

        oldRefreshToken.revoke();
        String newTokenStr = jwtTokenProvider.createRefreshTokenString();
        RefreshToken newRefreshToken = RefreshToken.builder()
                .principalId(oldRefreshToken.getPrincipalId())
                .principalType(oldRefreshToken.getPrincipalType())
                .token(newTokenStr)
                .createdAt(Instant.now())
                .expiresAt(Instant.now().plus(jwtProperties.refreshTokenTime(), ChronoUnit.DAYS))
                .build();

        oldRefreshToken.setReplacedByToken(newTokenStr);
        refreshTokenRepository.save(oldRefreshToken);
        refreshTokenRepository.save(newRefreshToken);

        JwtClaims claims = JwtClaims.builder()
                .id(oldRefreshToken.getPrincipalId())
                .userType(oldRefreshToken.getPrincipalType())
                .build();

        String newAccessToken = jwtTokenProvider.createAccessToken(claims);

        return TokenResponseDto.builder()
                .accessToken(newAccessToken)
                .refreshToken(refreshTokenStr)
                .build();
    }

}
