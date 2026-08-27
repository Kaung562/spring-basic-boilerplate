package com.springboot.eainlink.common.dto.auth;

import com.springboot.eainlink.user.dto.UserDto;
import lombok.Data;

@Data
public class LoginResponseDto {
    private UserDto user;
    private ProfileDto profile;
    private TokenResponseDto tokens;
}
