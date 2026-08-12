package com.springboot.boilerplate.common.dto;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PaginationDto {
    @Min(1)
    private int page = 1;
    @Min(1)
    private int size = 30;
}
