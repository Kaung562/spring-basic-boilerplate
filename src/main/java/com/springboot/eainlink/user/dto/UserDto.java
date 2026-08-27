package com.springboot.eainlink.user.dto;

import com.springboot.eainlink.customer.model.CustomerProfile;
import com.springboot.eainlink.user.model.User;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserDto {

    private String userName;
    private String email;
    private String phoneNumber;

    public static UserDto fromEntity(User user) {
        return UserDto.builder()
                .userName(user.getUserName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .build();
    }
}