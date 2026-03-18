package com.msb.monitor.task;

import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @author Haoran Ke -- Ryan
 */
@Component
@Slf4j
public class TestTask {

    @XxlJob("test")
    public void test(){
        System.out.println("Hello World");
    }


}
