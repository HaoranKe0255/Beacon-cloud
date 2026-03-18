package com.msb.api.filter.impl;

import com.alibaba.nacos.common.utils.StringUtils;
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

import java.util.Map;
import java.util.Set;

/**
 * @author Haoran Ke -- Ryan
 * 校验客户的短信签名模板是否正确
 */
@Service(value = "sign")
@Slf4j
public class SignCheckFilter implements CheckFilter {

    @Autowired
    private BeanconCacheClient beanconCacheClient;

    /**
     * 截取签名的开始索引
     */
    private final int SIGN_START_INDEX = 1;

    /**
     * 客户存储签名信息的字段
     */
    private final String CLIENT_SIGN_INFO = "signInfo";


    /**
     * 签名的id
     */
    private final String SIGN_ID = "id";

    @Override
    public void check(StandardSubmit submit) {
        log.info("【接口模块-校验签名】  校验ing......");

        //1. 判断短信内容有没有签名携带，是否有【】
        String text = submit.getText();
        if (!text.startsWith(ApiConstant.SIGN_PREFIX) || !text.contains(ApiConstant.SIGN_SUFFIX)) {
            log.info("【接口模块-校验签名】  无可用签名！！  text = {}", text);
            throw new ApiException(ExceptionEnums.ERROR_SIGN);
        }


        //2. 从短信中把签名截取出来
        String sign = text.substring(SIGN_START_INDEX, text.indexOf(ApiConstant.SIGN_SUFFIX));
         //如果你的签名是空或者null，一样报错
        if(StringUtils.isEmpty(sign)){
            log.info("【接口模块-校验签名】  无可用签名！！  text = {}", text);
            throw new ApiException(ExceptionEnums.ERROR_SIGN);
        }


        //3. 从缓存中查询客户绑定的签名
        Set<Map> set = beanconCacheClient.sMember(CacheConstant.CLIENT_SIGN + submit.getClientId());
         //如果缓存里的set是null或者size是0，那么报错，证明客户没有绑定签名
        if(set == null || set.size() == 0){
            log.info("【接口模块-校验签名】  无可用签名！！  text = {}", text);
            throw new ApiException(ExceptionEnums.ERROR_SIGN);
        }


        //4. 判断携带签名和绑定签名一样吗
        for (Map map : set) {
            if(sign.equals(map.get(CLIENT_SIGN_INFO))){
                //走到这里说明，签名判断匹配上了
                submit.setSign(sign);
                submit.setSignId(Long.parseLong(map.get(SIGN_ID) + ""));
                log.info("【接口模块-校验签名】  找到匹配签名  sign = {}", sign);
                return;
            }
        }


        //5. 到这里了，说明没有匹配的签名
        log.info("【接口模块-校验签名】  无可用签名！！  text = {}", text);
        throw new ApiException(ExceptionEnums.ERROR_SIGN);


    }


}
