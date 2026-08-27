package com.springboot.eainlink.common.config.jwt;

import com.springboot.eainlink.common.config.properties.JwtProperties;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.UUID;

@Slf4j
@Component
public class JwtTokenProvider {

    private static final String CLAIM_PHONE = "phone";
    private static final String CLAIM_MAIL = "mail";
    private static final String CLAIM_TYPE = "userType";
    private static final String CLAIM_ROLE = "role";
    private static final String ISSUER = "eainLink";

    private final Key secretKey;
    private final long accessTokenTime;

    public JwtTokenProvider(JwtProperties properties) {
        this.accessTokenTime = properties.accessTokenTime() * 60 * 1000;
        this.secretKey = Keys.hmacShaKeyFor(properties.secretKey().getBytes(StandardCharsets.UTF_8));
    }

    public String createAccessToken(JwtClaims claims) {
        JwtBuilder builder = Jwts.builder()
                .setId(UUID.randomUUID().toString())
                .setIssuer(ISSUER)
                .setSubject(claims.getId())
                .claim(CLAIM_PHONE, claims.getPhone())
                .claim(CLAIM_MAIL, claims.getMail())
                .claim(CLAIM_TYPE, claims.getUserType())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + accessTokenTime));

        if (claims.getRole() != null) {
            builder.claim(CLAIM_ROLE, claims.getRole());
        }

        return builder
                .signWith(secretKey, SignatureAlgorithm.HS512)
                .compact();
    }

    public String createRefreshTokenString() {
        byte[] randomBytes = new byte[256];
        new java.security.SecureRandom().nextBytes(randomBytes);
        return java.util.Base64.getUrlEncoder().withoutPadding().encodeToString(randomBytes);
    }

}
