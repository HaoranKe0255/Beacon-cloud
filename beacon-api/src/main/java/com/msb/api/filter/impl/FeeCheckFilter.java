package com.msb.api.filter.impl;

import com.msb.api.client.BeanconCacheClient;
import com.msb.api.filter.CheckFilter;
import com.msb.common.constant.ApiConstant;
import com.msb.common.constant.CacheConstant;
import com.msb.common.enums.ExceptionEnums;
import com.msb.common.exception.ApiException;
import com.msb.common.model.StandardSubmit;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Haoran Ke -- Ryan
 * 校验客户的余额
 */
@Service(value = "fee")
@Slf4j
public class FeeCheckFilter implements CheckFilter {

    @Autowired
    BeanconCacheClient beanconCacheClient;

    /**
     * 只要短信内容的文字长度小于70个字，那么按照一条处理
     */
    private final int MAX_LENGTH = 70;

    /**
     * 只要短信内容超过最大限制，那么按照67个字一条短信来收费
     */
    private final int LOOP_LENGTH = 67;

    /**
     * 缓存里的field
     */
    private final String BALANCE = "balance";

    @Override
    public void check(StandardSubmit submit) {
        log.info("【接口模块-校验余额】  校验ing......");

        //1. 从submit里拿出短信，然后拿到短信内容长度
        int length = submit.getText().length();


        //2. 判断长度，小于等于70算作一条，大于70，按照67字/条，算出短信费用
        if(length <= MAX_LENGTH) {
            //当前短信是一条
            submit.setFee(ApiConstant.SINGLE_FEE);
        }else{ //到了这里就代表，字数最小也是71了
            int strip = length % LOOP_LENGTH == 0 ? length / LOOP_LENGTH : length / LOOP_LENGTH + 1;
            //这里就得到了具体费用了
            submit.setFee(strip * ApiConstant.SINGLE_FEE);
        }


        //3. 从Redis缓存里查询余额
        Long balance = ((Integer)beanconCacheClient.hGet(CacheConstant.CLIENT_BALANCE + submit.getClientId(), BALANCE)).longValue();


        //4. 判断金额是否满足当前短信内容
        if(balance >= submit.getFee()) {
            log.info("【接口模块-校验余额】  用户金额充足！");
            return;
        }


        //5. 余额不足，抛异常
        log.info("【接口模块-校验余额】  客户余额不足");
        throw new ApiException(ExceptionEnums.BALANCE_NOT_ENOUGH);
    }


}
