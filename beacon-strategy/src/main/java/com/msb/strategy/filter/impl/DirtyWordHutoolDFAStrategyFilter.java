package com.msb.strategy.filter.impl;

import com.msb.common.constant.CacheConstant;
import com.msb.common.constant.RabbitMQConstants;
import com.msb.common.constant.SmsConstant;
import com.msb.common.enums.ExceptionEnums;
import com.msb.common.exception.StrategyException;
import com.msb.common.model.StandardReport;
import com.msb.common.model.StandardSubmit;
import com.msb.strategy.client.BeaconCacheClient;
import com.msb.strategy.filter.StrategyFilter;
import com.msb.strategy.util.DFAUtil;
import com.msb.strategy.util.ErrorSendMsgUtil;
import com.msb.strategy.util.HutoolDFAUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

/**
 * @author Haoran Ke -- Ryan
 * 敏感词校验
 */
@Service(value = "hutoolDFADirtyWord")
@Slf4j
public class DirtyWordHutoolDFAStrategyFilter implements StrategyFilter {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private BeaconCacheClient beaconCacheClient;

    @Autowired
    private ErrorSendMsgUtil errorSendMsgUtil;

    @Override
    public void strategy(StandardSubmit submit) {
        log.info("【策略模块-敏感词校验】  校验ing......");

        //1. 获取短信内容
        String text = submit.getText();


        //2. 调用DFA查看敏感词
        List<String> dirtyWords = HutoolDFAUtil.getDirtyWord(text);


        //3. 根据返回的set集合，判断是否包含敏感词
        if (dirtyWords != null && dirtyWords.size() > 0) {
            //5. 如果有敏感词，抛出异常/其他操作
            log.info("【策略模块-敏感词校验】 短信内容包含敏感词信息, dirtyWords = {}", dirtyWords);

            //=====================封装错误信息, 准备写日志=====================
            submit.setErrorMsg(ExceptionEnums.HAVE_DIRTY_WORD.getMessage() + "dirtyWords =" + dirtyWords.toString());
            errorSendMsgUtil.sendWriteLog(submit);

            //=====================发送状态报告=====================
            errorSendMsgUtil.sendPushReport(submit);

            //=====================抛出异常=====================
            throw new StrategyException(ExceptionEnums.HAVE_DIRTY_WORD);
        }

        //4. 如果校验通过
        log.info("【策略模块-敏感词校验】  校验通过，没有敏感词信息");

    }


}
