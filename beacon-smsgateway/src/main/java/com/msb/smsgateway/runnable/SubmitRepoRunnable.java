package com.msb.smsgateway.runnable;


import com.msb.common.constant.RabbitMQConstants;
import com.msb.common.constant.SmsConstant;
import com.msb.common.model.StandardReport;
import com.msb.common.model.StandardSubmit;
import com.msb.common.util.CMPP2ResultUtil;
import com.msb.common.util.CMPPDeliverMapUtil;
import com.msb.common.util.CMPPSubmitRePoMapUtil;
import com.msb.smsgateway.netty4.entity.CmppSubmitResp;
import com.msb.smsgateway.util.SpringUtil;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.BeanUtils;

/**
 * @author Haoran Ke -- Ryan
 */
public class SubmitRepoRunnable implements Runnable {

    private RabbitTemplate rabbitTemplate = SpringUtil.getBeanByClass(RabbitTemplate.class);

    private CmppSubmitResp submitResp;

    private final int OK = 0;

    public SubmitRepoRunnable(CmppSubmitResp submitResp) {
        this.submitResp = submitResp;
    }

    @Override
    public void run() {

        StandardReport report = null;

        //1. 拿到自增id，并且从ConcurrentHashMap中获取到存储的submit
        StandardSubmit submit = CMPPSubmitRePoMapUtil.remove(submitResp.getSequenceId());

        //2. 根据运营商返回的result，确认短信状态并且封装submit
        int result = submitResp.getResult();
        if(result != OK){
            //进入到这里，说明运营商的提交应答中回馈的失败的情况
            String resultByMessage = CMPP2ResultUtil.getResultMessage(result);
            submit.setReportState(SmsConstant.REPORT_FAILURE);
            submit.setErrorMsg(resultByMessage);
        } else {
            //如果没进入这个if中，说明运营商成功的接收到发送短信的任务，这边完成 操作3
            //3. 将submit封装为report临时存储，以便运营商返回状态码时，可以再次获取到信息
            report = new StandardReport();
            BeanUtils.copyProperties(submit,report);
            CMPPDeliverMapUtil.put(submitResp.getMsgId() + "", report);
        }

        //4. 将封装好的submit 扔到RabbitMQ中，让搜索模块记录信息
        rabbitTemplate.convertAndSend(RabbitMQConstants.SMS_WRITE_LOG,submit);

    }


}
