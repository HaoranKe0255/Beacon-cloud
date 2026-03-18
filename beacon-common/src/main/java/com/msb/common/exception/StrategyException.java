package com.msb.common.exception;

import com.msb.common.enums.ExceptionEnums;
import lombok.Getter;

/**
 * @author Haoran Ke -- Ryan
 * 策略模块的异常对象
 */
@Getter
public class StrategyException extends RuntimeException {

    private Integer code;


    public StrategyException(String message, Integer code) {
        super(message);
        this.code = code;
    }

    public StrategyException(ExceptionEnums enums) {
        super(enums.getMessage());
        this.code = enums.getCode();
    }
}
