package com.springboot.eainlink.customer.dto;

import com.springboot.eainlink.customer.model.CustomerProfile;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerProfileDto {
    private String name;

    public static CustomerProfileDto fromEntity(CustomerProfile customerProfile){
        if (customerProfile == null){
            return null;
        }

        return CustomerProfileDto.builder()
                .name(customerProfile.getName())
                .build();
    }
}
