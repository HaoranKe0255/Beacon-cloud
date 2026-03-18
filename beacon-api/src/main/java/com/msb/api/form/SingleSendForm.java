package com.msb.api.form;

import lombok.Data;
import org.hibernate.validator.constraints.Range;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author Haoran Ke -- Ryan
 */
@Data
public class SingleSendForm {

    /**
     * 客户的apikey
     */
    @NotBlank(message = "apikey不能为空")
    private String apikey;

    /**
     * 客户的手机号
     */
    @NotBlank(message = "手机号不能为空")
    private String mobile;

    /**
     * 客户的短信内容
     */
    @NotBlank(message = "短信内容不能为空")
    private String text;

    /**
     * 用户业务内的uid
     */
    private String uid;

    /**
     * 短信类型  0-验证码短信 1-通知类短信 2-营销类短信
     */
    @Range(min = 0, max = 2, message = "短信类型只能是0-2的整数！")
    @NotNull(message = "短信类型不允许为空！")
    private Integer state;
}
