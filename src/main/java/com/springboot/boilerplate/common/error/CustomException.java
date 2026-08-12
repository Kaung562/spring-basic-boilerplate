package com.springboot.boilerplate.common.error;

import lombok.Getter;

@Getter
public class CustomException extends RuntimeException{

    private final String errorCode;
    private final String messageKey;
    private final int status;
    private final Object[] args;

    public CustomException(ErrorCode errorCode) {
        super(errorCode.getMessageKey());
        this.errorCode = errorCode.getCode();
        this.messageKey = errorCode.getMessageKey();
        this.status = errorCode.getStatus().value();
        this.args = null;
    }

    public CustomException(ErrorCode errorCode, Object[] args) {
        super(errorCode.getMessageKey());
        this.errorCode = errorCode.getCode();
        this.messageKey = errorCode.getMessageKey();
        this.status = errorCode.getStatus().value();
        this.args = args;
    }
}
