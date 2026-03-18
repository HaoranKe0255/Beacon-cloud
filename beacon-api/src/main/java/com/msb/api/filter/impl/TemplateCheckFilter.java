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

import java.util.Map;
import java.util.Set;

/**
 * @author Haoran Ke -- Ryan
 * 校验客户的模板是否正确
 */
@Service(value = "template")
@Slf4j
public class TemplateCheckFilter implements CheckFilter {

    @Autowired
    private BeanconCacheClient beanconCacheClient;

    /**
     * 模板信息中的具体的模板数据内容
     */
    private final String TEMPLATE_TEXT = "templateText";

    /**
     * 模板占位符
     */
    private final String TEMPLATE_PLACEHOLDER = "#";

    @Override
    public void check(StandardSubmit submit) {
        log.info("【接口模块-校验模板】  校验ing......");

        //1. 从submit中获取短信内容，签名信息，签名id
        String text = submit.getText();
        String sign = submit.getSign();
        Long signId = submit.getSignId();


        //2. 将短信内容的签名去掉，然后获得去掉签名的短信内容
        String replaceText = text.replace(ApiConstant.SIGN_PREFIX + sign + ApiConstant.SIGN_SUFFIX, "");


        //3. 从缓存中，根据签名的id，查到所有绑定的模板
        Set<Map> templates = beanconCacheClient.sMember(CacheConstant.CLIENT_TEMPLATE + signId);


        //4. 遍历签名绑定的所有模板信息
        if(templates != null && templates.size()>0){
            for (Map template : templates) {
                //4.1 将模板内容和短信具体内容做匹配--true--匹配成功
                String templateText = (String)template.get(TEMPLATE_TEXT);
                if(replaceText.equals(templateText)){
                    log.info("【接口模块-校验模板】  校验模板通过，templateText = {}", templateText);
                    return;
                }

                //4.2 判断模板中是否只包含一个变量，如果是，直接让短信内容匹配前缀和后缀
                if(templateText != null && templateText.contains(TEMPLATE_PLACEHOLDER)
                        && templateText.length() - templateText.replace(TEMPLATE_PLACEHOLDER, "").length() == 2){
                    //可以确认模板不为空，且包含#符号，而且有两个符号，代表是一个占位符变量
                    //获取模板撇去占位符后的前后缀
                    String templateTextPrefix = templateText.substring(0,templateText.indexOf(TEMPLATE_PLACEHOLDER));
                    String templateTextSuffix = templateText.substring(templateText.lastIndexOf(TEMPLATE_PLACEHOLDER) + 1);

                    if(replaceText.startsWith(templateTextPrefix) && replaceText.endsWith(templateTextSuffix)){
                        //当前的短信内容匹配短信模板
                        log.info("【接口模块-校验模板】  校验模板通过，templateText = {}", templateText);
                        return;
                    }
                }

            }
        }

        //5. 模板校验失败
        log.info("【接口模块-校验模板】  无可用模板，text = {}", text);
        throw new ApiException(ExceptionEnums.ERROR_TEMPLATE);
    }



}
