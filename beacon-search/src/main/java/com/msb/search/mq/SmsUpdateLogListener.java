package com.msb.search.mq;

import com.msb.common.constant.RabbitMQConstants;
import com.msb.common.model.StandardReport;
import com.msb.search.service.SearchService;
import com.msb.search.utils.SearchUtils;
import com.rabbitmq.client.Channel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Haoran Ke -- Ryan
 */
@Component
@Slf4j
public class SmsUpdateLogListener {


    @Autowired
    private SearchService searchService;

    @RabbitListener(queues = {RabbitMQConstants.SMS_GATEWAY_DEAD_QUEUE})
    public void consume(StandardReport report, Channel channel, Message message) throws IOException {
        log.info("【搜索模块-修改日志】接收到修改日志的消息 report = {}", report);
        //将report对象存入ThreadLocal中，方便在搜索模块中获取
        SearchUtils.set(report);

        //调用搜索模块完成的操作
        Map<String,Object> doc = new HashMap<>();
        doc.put("reportState",report.getReportState());
        searchService.update(SearchUtils.INDEX + SearchUtils.getYear(),report.getSequenceId().toString(),doc);


        //ack
        channel.basicAck(message.getMessageProperties().getDeliveryTag(),false);
    }


}
