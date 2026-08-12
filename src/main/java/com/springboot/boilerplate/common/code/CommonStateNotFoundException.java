package com.springboot.boilerplate.common.code;

import com.springboot.boilerplate.common.error.CustomException;
import com.springboot.boilerplate.common.error.ErrorCode;

public class CommonStateNotFoundException extends CustomException {
    public CommonStateNotFoundException(String value) {
        super(ErrorCode.NOT_FOUND);
    }
}
