package com.msb.common.enums;

import lombok.Getter;

/**
 * @author Haoran Ke -- Ryan
 */
@Getter
public enum MobileOperatorEnum {

    CHINA_MOBILE(1,"移动"),
    CHINA_UNICOM(2,"联通"),
    CHINA_TELECOM(3,"电信"),
    UNKNOWN(0,"未知");

    private Integer operarotId;

    private String operatorName;


    MobileOperatorEnum(Integer operarotId, String operatorName) {
        this.operarotId = operarotId;
        this.operatorName = operatorName;
    }
}
