package com.msb.common.util;

import com.msb.common.enums.MobileOperatorEnum;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Haoran Ke -- Ryan
 */
public class OperatorUtil {

    private static Map<String, Integer> operators = new HashMap();

    static{
        MobileOperatorEnum[] operatorsEnums = MobileOperatorEnum.values();
        for (MobileOperatorEnum operatorEnum : operatorsEnums) {
            operators.put(operatorEnum.getOperatorName(),operatorEnum.getOperarotId());
        }
    }


    /**
     * 根据运营商名称，获取运营商id
     * @param operatorName
     * @return
     */
    public static Integer getOperarotIdByOperatorName(String operatorName){
        return operators.get(operatorName);
    }


}
