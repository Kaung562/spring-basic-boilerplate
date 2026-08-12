package com.springboot.boilerplate.common.error;


import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {

    NOT_FOUND("COMMON_001", "error.not.found", HttpStatus.NOT_FOUND),
    INTERNAL_SERVER_ERROR("COMMON_002", "internal.server.error", HttpStatus.INTERNAL_SERVER_ERROR),
    INVALID_INPUT_VALUE("COMMON_003", "invalid.input.value", HttpStatus.BAD_REQUEST),
    FORBIDDEN("COMMON_004", "forbidden", HttpStatus.FORBIDDEN),
    UNAUTHORIZED("COMMON_005", "unauthorized", HttpStatus.FORBIDDEN);

    private final String code;
    private final String messageKey;
    private final HttpStatus status;


    ErrorCode(String code, String messageKey, HttpStatus status) {
        this.code = code;
        this.messageKey = messageKey;
        this.status = status;
    }
}
