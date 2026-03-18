package com.msb.strategy.config;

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
     * 号段补全的队列
     * @return
     */
    @Bean
    public Queue preSendQueue() {
        return QueueBuilder.durable(RabbitMQConstants.MOBILE_AREA_OPERATOR).build();
    }


    /**
     * 写日志的队列
     * @return
     */
    @Bean
    public Queue writeLogQueue() {
        return QueueBuilder.durable(RabbitMQConstants.SMS_WRITE_LOG).build();
    }


    /**
     * 推送状态报告的队列
     * @return
     */
    @Bean
    public Queue pushReportQueue() {
        return QueueBuilder.durable(RabbitMQConstants.SMS_PUSH_REPORT).build();
    }


}
