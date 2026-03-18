package com.msb.strategy.filter.impl;

import com.msb.common.constant.CacheConstant;
import com.msb.common.enums.ExceptionEnums;
import com.msb.common.exception.StrategyException;
import com.msb.common.model.StandardSubmit;
import com.msb.strategy.client.BeaconCacheClient;
import com.msb.strategy.filter.StrategyFilter;
import com.msb.strategy.util.ErrorSendMsgUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Haoran Ke -- Ryan
 * 黑名单校验
 */
@Service(value = "blackClient")
@Slf4j
public class BlackClientStrategyFilter implements StrategyFilter {

    @Autowired
    private BeaconCacheClient beaconCacheClient;

    @Autowired
    private ErrorSendMsgUtil  errorSendMsgUtil;

    //黑名单默认的value
    private final String TRUE = "1";

    @Override
    public void strategy(StandardSubmit submit) {
        log.info("【策略模块-客户级别黑名单校验】  校验ing......");


        //1. 获取发送短信的手机号 以及客户的id
        String mobile = submit.getMobile();
        Long clientId = submit.getClientId();

        //2. 调用redis查询
        String value = beaconCacheClient.getString(CacheConstant.BLACK + clientId + CacheConstant.SEPARATE + mobile);

        //3. 如果查询的结果不为"1"，代表是客户黑名单
        if (TRUE.equals(value)) {
            log.info("【策略模块-客户级别黑名单校验】  当前发送的手机号是客户黑名单！ mobile = {}", mobile);
            submit.setErrorMsg(ExceptionEnums.BLACK_CLIENT.getMessage() + ",mobile = " + mobile);
            errorSendMsgUtil.sendWriteLog(submit);
            errorSendMsgUtil.sendPushReport(submit);
            throw new StrategyException(ExceptionEnums.BLACK_CLIENT);
        }

        //4. 不是1，正常结束
        log.info("【策略模块-客户级别黑名单校验】  当前手机号不是客户黑名单！");


    }



}
