package com.msb.common.model;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author Haoran Ke -- Ryan
 * 状态报告推送等操作时用的类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StandardReport implements Serializable {

    /**
     * 网关运营商，可以方便查询客户的状态报告的推送信息
     */
    private String apikey;


    /**
     * 针对当前短信的唯一标识，雪花算法
     */
    private Long sequenceId;


    /**
     * 客户端Id，基于apikey查询缓存模块，得到客户id
     */
    private Long clientId;


    /**
     * 客户业务内的id，客户的请求会传递
     */
    private String uid;


    /**
     * 目标手机号，客户的请求会传递
     */
    private String mobile;


    /**
     * 短信发送时间，当前系统时间
     */
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime sendTime;


    /**
     * 短信的发送状态， 0-等待/发送ing， 1-成功！， 2-失败！  默认是0
     */
    private int reportState;


    /**
     * 短信发送失败的原因是上面，记录在当前属性
     */
    private String errorMsg;


    /**
     * 回调信息
     */
    private Integer isCallback;


    /**
     * 回调的路径
     */
    private String callbackUrl;


    /**
     * 推送报告重试的次数
     */
    private Integer resendCount = 0;

    /**
     * 如果第一次修改操作，默认是false，如果是第二次投递，需要记录日志信息
     */
    private Boolean reUpdate = false;

}
