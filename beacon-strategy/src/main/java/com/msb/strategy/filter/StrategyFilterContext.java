package com.msb.strategy.filter;

import com.msb.common.constant.CacheConstant;
import com.msb.common.model.StandardSubmit;
import com.msb.strategy.client.BeaconCacheClient;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * @author Haoran Ke -- Ryan
 * 策略模块校验链的执行
 */
@Component
@Slf4j
public class StrategyFilterContext {

    //泛型注入，拿到所有的校验信息
    @Autowired
    private Map<String, StrategyFilter> strategyFilterMap;

    //注入CacheClient
    @Autowired
    BeaconCacheClient beaconCacheClient;


    private final String CLIENT_FILTERS = "clientFilters";


    /**
     * 当前check方法用于管理校验链的顺序
     */
    public void strategy(StandardSubmit submit){
        //1. 基于redis，获取客户对应的校验信息
        String filters = beaconCacheClient.hGet(CacheConstant.CLIENT_BUSINESS + submit.getApikey(), CLIENT_FILTERS);


        //2. 健壮性校验，基于逗号分隔遍历
        String[] filterArray;
        if (filters != null && (filterArray = filters.split(",")).length > 0){
            //到这里，确定获取的校验信息不是null，且有数据在数组里
            for (String strategy : filterArray) {
                //3. 遍历时，从strategyFilterMap中获取到需要执行的校验信息，执行
                StrategyFilter strategyFilter = strategyFilterMap.get(strategy);
                if (strategyFilter != null){
                    strategyFilter.strategy(submit);
                }
            }
        }


    }



}
