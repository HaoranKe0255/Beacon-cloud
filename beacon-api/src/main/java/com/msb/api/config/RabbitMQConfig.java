package com.msb.api.config;

import com.msb.common.constant.RabbitMQConstants;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author Haoran Ke -- Ryan
 *
 */

@Configuration
public class RabbitMQConfig {


    /**
     * 接口模块发送到策略模块的队列
     * @return
     */
    @Bean
    public Queue preSendQueue() {
        return QueueBuilder.durable(RabbitMQConstants.SMS_PRE_SEND).build();
    }
}
