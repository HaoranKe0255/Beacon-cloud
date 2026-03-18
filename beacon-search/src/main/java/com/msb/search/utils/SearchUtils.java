package com.msb.search.utils;

import com.msb.common.model.StandardReport;

import java.time.LocalDateTime;

/**
 * @author Haoran Ke -- Ryan
 */
public class SearchUtils {

    /**
     * 索引前缀
     */
    public static final String INDEX = "sms_submit_log_";

    /**
     * 获取年份信息
     * @return
     */
    public static String getYear(){
        return LocalDateTime.now().getYear() + "";
    }


    //ThreadLocal操作
    private static ThreadLocal<StandardReport> reportThreadLocal = new ThreadLocal<>();

    public static void set(StandardReport report) {
        reportThreadLocal.set(report);
    }

    public static StandardReport get(){
        return reportThreadLocal.get();
    }


    public static void remove(){
        reportThreadLocal.remove();
    }


}
