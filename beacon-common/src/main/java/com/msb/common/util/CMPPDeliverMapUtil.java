package com.msb.common.util;

import com.msb.common.model.StandardReport;

import java.util.concurrent.ConcurrentHashMap;

/**
 * @author Haoran Ke -- Ryan
 * 用于CMPP的状态回调时，获取核心信息的方式
 */
public class CMPPDeliverMapUtil {

    private static ConcurrentHashMap<String, StandardReport> map = new ConcurrentHashMap<>();


    public static void put(String msgId, StandardReport submit){
        map.put(msgId, submit);
    }

    public static StandardReport get(String msgId){
        return map.get(msgId);
    }

    public static StandardReport remove(String msgId){
        return map.remove(msgId);
    }


}
