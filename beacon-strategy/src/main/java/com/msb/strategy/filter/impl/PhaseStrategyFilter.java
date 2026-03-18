package com.msb.strategy.filter.impl;

import com.alibaba.nacos.common.utils.StringUtils;
import com.msb.common.constant.CacheConstant;
import com.msb.common.constant.RabbitMQConstants;
import com.msb.common.model.StandardSubmit;
import com.msb.common.util.OperatorUtil;
import com.msb.strategy.client.BeaconCacheClient;
import com.msb.strategy.filter.StrategyFilter;
import com.msb.strategy.util.MobileOperatorUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Haoran Ke -- Ryan
 * 号段补全，获取手机号的运营商以及对应的归属地
 */

@Service(value = "phase")
@Slf4j
public class PhaseStrategyFilter implements StrategyFilter {
    /**
     * 手机号前7位
     */
    private final int MOBILE_START = 0;
    private final int MOBILE_END = 7;
    /**
     * 分隔区域和运营商标识
     */
    private final String SEPARATOR = ",";
    /**
     * 校验的长度
     */
    private final int LENGTH = 2;
    /**
     * 未知的情况
     */
    private final String UNKNOWN = "未知 未知,未知";

    @Autowired
    private BeaconCacheClient beaconCacheClient;

    @Autowired
    private MobileOperatorUtil mobileOperatorUtil;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Override
    public void strategy(StandardSubmit submit) {
        log.info("【策略模块-号段补齐】  补全ing......");

        //1. 根据standardsubmit对象里存的手机号的前7位，去缓存里查询手机号信息    这里是包括0不包括7
        String mobile = submit.getMobile().substring(MOBILE_START, MOBILE_END);
        String mobileInfo = beaconCacheClient.getString(CacheConstant.PHASE + mobile);


        getMobileInfo: if(StringUtils.isEmpty(mobileInfo)){
            //2. 如果缓存里查询不到，需要调用第三方接口，查询手机号对应信息
            mobileInfo = mobileOperatorUtil.getMobileInfoBy360(mobile);
            if(!StringUtils.isEmpty(mobileInfo)){
                //3. 调用三方接口，发送消息到MQ，并且同步到MySQL和Redis中
                rabbitTemplate.convertAndSend(RabbitMQConstants.MOBILE_AREA_OPERATOR,submit.getMobile());
                break getMobileInfo;
            }

            mobileInfo = UNKNOWN;
        }


        //4. 无论从redis缓存里查到手机号信息还是第三方查询到手机号信息，例如   山东 济南,联通   ，都封装到StandardSubmit对象中
        String[] areaAndOperator = mobileInfo.split(SEPARATOR);
        if(areaAndOperator.length == LENGTH){
            submit.setArea(areaAndOperator[0]);
            submit.setOperatorId(OperatorUtil.getOperarotIdByOperatorName(areaAndOperator[1]));
        }



    }


}
