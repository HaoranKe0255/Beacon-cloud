package com.msb.strategy.util;

import com.msb.common.constant.CacheConstant;
import com.msb.common.constant.RabbitMQConstants;
import com.msb.common.constant.SmsConstant;
import com.msb.common.enums.ExceptionEnums;
import com.msb.common.model.StandardReport;
import com.msb.common.model.StandardSubmit;
import com.msb.strategy.client.BeaconCacheClient;
import org.apache.commons.lang.StringUtils;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author Haoran Ke -- Ryan
 */
@Component
public class ErrorSendMsgUtil {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private BeaconCacheClient beaconCacheClient;


    /**
     * 策略模块没有通过，发送  写日志  操作
     * @param submit
     */
    public void sendWriteLog(StandardSubmit submit) {
        submit.setReportState(SmsConstant.REPORT_FAILURE);
        //发送消息到 写日志  队列
        rabbitTemplate.convertAndSend(RabbitMQConstants.SMS_WRITE_LOG, submit);
    }


    /**
     * 策略模块没有通过，发送 状态报告
     * @param submit
     */
    public void sendPushReport(StandardSubmit submit) {
        //发送状态报告的消息前，需要将report对象数据封装

        //查询客户的回调信息
        Integer isCallback = beaconCacheClient.hGetInteger(CacheConstant.CLIENT_BUSINESS + submit.getApikey(), "isCallback");

        //查看客户是否需要回调
        if (isCallback == 1){
            //如果需要回调，那么就再次查看客户的回调地址
            String callbackUrl = beaconCacheClient.hGet(CacheConstant.CLIENT_BUSINESS + submit.getApikey(), "callbackUrl");
            //如果回调地址不为空，
            if (!StringUtils.isEmpty(callbackUrl)){
                //封装客户的报告推送信息，那就再开始封装StandardReport，推送状态报告不能发StandardSubmit，里面有很多敏感信息，状态报告不需要
                StandardReport report = new StandardReport();
                BeanUtils.copyProperties(submit, report);
                report.setIsCallback(isCallback);
                report.setCallbackUrl(callbackUrl);

                //发送回调报告到RabbitMQ
                rabbitTemplate.convertAndSend(RabbitMQConstants.SMS_PUSH_REPORT, report);
            }
        }
    }



}
