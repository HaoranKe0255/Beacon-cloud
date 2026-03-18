package com.msb.strategy.mq;

import com.msb.common.constant.RabbitMQConstants;
import com.msb.common.exception.StrategyException;
import com.msb.common.model.StandardSubmit;
import com.msb.strategy.filter.StrategyFilter;
import com.msb.strategy.filter.StrategyFilterContext;
import com.rabbitmq.client.Channel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * @author Haoran Ke -- Ryan
 * 监听接口模块推送过来的消息
 */
@Component
@Slf4j
public class PreSendListener {

    /**
     * 整个策略模块的校验
     */
    @Autowired
    private StrategyFilterContext strategyFilterContext;

    @RabbitListener(queues = RabbitMQConstants.SMS_PRE_SEND)
    public void listen(StandardSubmit submit, Message message, Channel channel) throws IOException {
        log.info("【策略模块-接收消息】接收到接口模块发送的消息 submit = {}", submit);

        //处理业务......
        try {
            strategyFilterContext.strategy(submit);
            log.info("【策略模块-消费消息完毕】手动ack");
            channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
        } catch (StrategyException e) {
            log.info("【策略模块-消费消息失败】校验未通过，msg = {}", e.getMessage());
            channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
        }
    }


}
