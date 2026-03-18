package com.msb.common.exception;

import com.msb.common.enums.ExceptionEnums;
import lombok.Getter;

/**
 * @author Haoran Ke -- Ryan
 */
@Getter
public class ApiException extends RuntimeException {

    private Integer code;


    public ApiException(String message, Integer code) {
        super(message);
        this.code = code;
    }

    public ApiException(ExceptionEnums enums) {
        super(enums.getMessage());
        this.code = enums.getCode();
    }
}
