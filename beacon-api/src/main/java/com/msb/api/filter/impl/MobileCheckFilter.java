package com.msb.api.filter.impl;

import com.alibaba.nacos.common.utils.StringUtils;
import com.msb.api.filter.CheckFilter;
import com.msb.api.util.PhoneFormatCheckUtil;
import com.msb.common.enums.ExceptionEnums;
import com.msb.common.exception.ApiException;
import com.msb.common.model.StandardSubmit;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author Haoran Ke -- Ryan
 * 校验需要接收的手机号格式合法性
 */
@Service(value = "mobile")
@Slf4j
public class MobileCheckFilter implements CheckFilter {

    @Override
    public void check(StandardSubmit submit) {
        log.info("【接口模块-校验手机号】  校验ing......");

        String mobile = submit.getMobile();

        if(!StringUtils.isEmpty(mobile) && PhoneFormatCheckUtil.isChinaPhone(mobile)){
            //如果进来了，代表手机号没问题

            log.info("【接口模块-校验手机号】  手机号格式合法  mobile = {}", mobile);
            return;
        }

        log.info("【接口模块-校验手机号】  手机号格式不正确mobile = {}", mobile);
        throw new ApiException(ExceptionEnums.ERROR_MOBILE);
    }


}
