package com.springboot.eainlink.common.repo;

import com.springboot.eainlink.common.model.auth.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken,String> {
    Optional<RefreshToken> findByToken(String token);
    void deleteByPrincipalIdAndPrincipalType(String principalId, String principalType);
}
