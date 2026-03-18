package com.msb.api.filter.impl;

import com.msb.api.client.BeanconCacheClient;
import com.msb.api.filter.CheckFilter;
import com.msb.common.constant.CacheConstant;
import com.msb.common.enums.ExceptionEnums;
import com.msb.common.exception.ApiException;
import com.msb.common.model.StandardSubmit;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * @author Haoran Ke -- Ryan
 * 校验客户的IP是否是白名单
 */
@Service(value = "ip")
@Slf4j
public class IPCheckFilter implements CheckFilter {

    @Autowired
    private BeanconCacheClient beanconCacheClient;


    private final String IP_ADDRESS = "ipAddress";


    @Override
    public void check(StandardSubmit submit) {
        log.info("【接口模块-校验ip】  校验ing......");
        //1. 根据CacheClient接口，去缓存查询，根据客户端apikey以及ipaddress 直接去查询客户的ip白名单
        List<String> ip = (List<String>)beanconCacheClient.hGet(CacheConstant.CLIENT_BUSINESS + submit.getApikey(), IP_ADDRESS);
        submit.setIp(ip);

        //2. 判断ip白名单
        //如果客户未设置ip白名单，也就是如果白名单是null或者空，那么认为什么ip都能访问
        //如果设置了ip白名单，
        if(CollectionUtils.isEmpty(ip)|| ip.contains(submit.getRealIP())){
            log.info("【接口模块-校验ip】  客户请求的ip合法！");
            return;
        }

        //3. 如果ip白名单不为空，且客户端的ip不在白名单和真实ip里
        log.info("【接口模块-校验ip】  请求的ip不在白名单里");
        throw new ApiException(ExceptionEnums.IP_NOT_WHITE);

    }


}
