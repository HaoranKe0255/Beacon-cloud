package com.msb.api.controller;

import com.msb.api.filter.CheckFilterContext;
import com.msb.api.form.SingleSendForm;
import com.msb.api.util.R;
import com.msb.api.vo.ResultVO;
import com.msb.common.constant.RabbitMQConstants;
import com.msb.common.enums.ExceptionEnums;
import com.msb.common.model.StandardSubmit;
import com.msb.common.util.SnowFlakeUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;

/**
 * @author Haoran Ke -- Ryan
 *
 *            这个接口是，单条短信验证的接口
 */
@RestController
@RequestMapping("/sms")
@Slf4j
@RefreshScope
public class SmsController {
    /**
     * 从配置文件里取出来---------获取客户端IP地址的请求头信息
     */
    @Value("${headers}")
    private String headers;

    /**
     * 基于请求头获取信息时，可能获取到的未知信息
     */
    private final String UNKNOWN = "unknown";

    /**
     * 如果是当前请求头获取IP地址，需要截取到第一个逗号
     */
    private final String X_FORWARDED_FOR = "x-forwarded-for";


    //==================================================
    @Autowired
    private CheckFilterContext checkFilterContext;

    @Autowired
    private SnowFlakeUtil snowFlakeUtil;

    @Autowired
    private RabbitTemplate rabbitTemplate;




    @PostMapping(value = "/single_send",produces = "application/json;charset=utf-8")
    public ResultVO singleSend(@RequestBody @Validated SingleSendForm singleSendForm, BindingResult bindingResult, HttpServletRequest request) {
        //1. 校验参数
        if(bindingResult.hasErrors()){
            String msg = bindingResult.getFieldError().getDefaultMessage();
            log.info("【接口模块-单条短信Controller】 参数不合法 msg = {}",msg);
            return R.error(ExceptionEnums.PARAMETER_ERROR.getCode(), msg);
        }

        //========================获取客户端的真实的IP地址======================
        String ip = this.getRealIP(request);

        System.out.println(ip);

        //========================构建StandardSubmit，各种封装校验======================
        StandardSubmit submit = new StandardSubmit();
        submit.setRealIP(ip);
        submit.setApikey(singleSendForm.getApikey());
        submit.setMobile(singleSendForm.getMobile());
        submit.setText(singleSendForm.getText());
        submit.setState(singleSendForm.getState());
        submit.setUid(singleSendForm.getUid());


        //========================调用策略模式里的校验链去逐一验证校验链的东西======================
        checkFilterContext.check(submit);


        //========================基于雪花算法生成唯一id，并且添加到StandardSubmit对象中,并且设置发送时间======================
        submit.setSequenceId(snowFlakeUtil.nextId());
        submit.setSendTime(LocalDateTime.now());


        //========================发送到MQ，交给策略模块处理======================
        rabbitTemplate.convertAndSend(RabbitMQConstants.SMS_PRE_SEND, submit,new CorrelationData(submit.getSequenceId().toString()));


        //========================如果没有问题，就返回接收成功======================
        return R.ok();
    }


    /**
     * 获取客户端真实的IP地址方法
     */
    private String getRealIP(HttpServletRequest request) {
        //1. 声明返回的真实的ip地址
        String ip;

        //2. 遍历请求头信息
        for (String header : headers.split(",")) {
            //健壮性校验
            if (!StringUtils.isEmpty(header)){

                //基于request从请求头里获取ip地址
                ip = request.getHeader(header);

                //只要获取到的ip地址不是null，且不是空串，也不是unknown
                if(!StringUtils.isEmpty(ip) && !UNKNOWN.equalsIgnoreCase(ip)){
                    //判断请求头是否是x-forwarded-for,而且要多个且用逗号分开，不然直接返回就行
                    if(X_FORWARDED_FOR.equalsIgnoreCase(header) && ip.indexOf(',') > 0){
                        ip = ip.substring(0, ip.indexOf(","));
                    }

                    //返回ip地址
                    return ip;
                }
            }
        }
        //3. 如果请求头都没有获取到真实的ip地址，基于传统获取一个IP
        return request.getRemoteAddr();
    }




}
