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
import java.util.List;

/**
 * @author Haoran Ke -- Ryan
 *
 * 在接口模块，到策略模块，到短信网关模块，需要做校验和封装的POJO类对象，这个类贯串整个项目
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StandardSubmit implements Serializable {

    /**
     * 针对当前短信的唯一标识，雪花算法
     */
    private Long sequenceId;


    /**
     * 客户端Id，基于apikey查询缓存模块，得到客户id
     */
    private Long clientId;


    /**
     * 客户的ip白名单，查询缓存
     */
    private List<String> ip;


    /**
     * 客户业务内的id，客户的请求会传递
     */
    private String uid;


    /**
     * 目标手机号，客户的请求会传递
     */
    private String mobile;


    /**
     * 短信内容的签名，客户的请求会传递，只需要在短信内容基于【】里的内容获取出来
     */
    private String sign;


    /**
     * 短信内容，客户的请求会传递
     */
    private String text;


    /**
     * 短信发送时间，当前系统时间
     */
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime sendTime;


    /**
     * 当前短信的费用，计算短信内容的文字，70个字一条。超出的部分67个字一条。 单位是厘
     */
    private Long fee;


    /**
     * 目标手机号的运营商（策略模块）
     */
    private Integer operatorId;


    /**
     * 目标手机号的归属地区号（策略模块）
     */
    private Integer areaCode;


    /**
     * 目标手机号的归属地（策略模块）
     */
    private String area;


    /**
     * 通道下发的源号码（策略模块）
     */
    private String srcNumber;


    /**
     * 通道的id信息，有了它就知道现在选择的是什么通道 （策略模块）
     */
    private Long channelId;


    /**
     * 短信的发送状态， 0-等待/发送ing， 1-成功！， 2-失败！  默认是0
     */
    private int reportState;


    /**
     * 短信发送失败的原因是上面，记录在当前属性
     */
    private String errorMsg;


    //=========================
    /**
     * 获取到的客户端的真实IP地址
     */
    private String realIP;


    /**
     * 客户端请求携带的apikey
     */
    private String apikey;


    /**
     * 短信类型码，0-验证码短信，1-通知类短信，2-营销类短信
     */
    private int state;


    /**
     * 签名的id
     */
    private Long signId;


    /**
     * 是否携号转网   isTransfer  = true 代表 做了携号转网
     */
    private Boolean isTransfer = false;


    /**
     * 针对一小时限流规则存储的系统时间毫秒值
     */
    private Long oneHourLimitMilli;



    //后续再封装


}
