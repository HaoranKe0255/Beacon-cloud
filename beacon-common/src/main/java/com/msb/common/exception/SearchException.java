package com.msb.common.exception;

import com.msb.common.enums.ExceptionEnums;
import lombok.Getter;

/**
 * @author Haoran Ke -- Ryan
 * 搜索模块的异常对象
 */
@Getter
public class SearchException extends RuntimeException {

    private Integer code;


    public SearchException(String message, Integer code) {
        super(message);
        this.code = code;
    }

    public SearchException(ExceptionEnums enums) {
        super(enums.getMessage());
        this.code = enums.getCode();
    }
}
