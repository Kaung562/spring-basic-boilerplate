package com.springboot.boilerplate.common.response;

import lombok.*;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse <T> {
    private int status;
    private String message;
    private T data;
    private static final String DEFAULT_MESSAGE = "OK";

    public static <T> ApiResponse<T> success(T data, HttpStatus status) {
        return ApiResponse.<T>builder()
                .status(status.value())
                .message(DEFAULT_MESSAGE)
                .data(data)
                .build();
    }

    public static ApiResponse<Void> create() {
        return ApiResponse.<Void>builder()
                .status(HttpStatus.CREATED.value())
                .message(DEFAULT_MESSAGE)
                .data(null)
                .build();
    }


}
