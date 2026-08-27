package com.springboot.eainlink.common.code;

import com.springboot.eainlink.common.error.CustomException;
import com.springboot.eainlink.common.error.ErrorCode;

public class CommonStateNotFoundException extends CustomException {
    public CommonStateNotFoundException(String value) {
        super(ErrorCode.NOT_FOUND);
    }
}
