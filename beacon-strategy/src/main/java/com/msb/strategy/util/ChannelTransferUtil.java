package com.msb.strategy.util;

import com.msb.common.model.StandardSubmit;

import java.util.Map;

/**
 * @author Haoran Ke -- Ryan
 *
 * 通道转换留的口子
 */
public class ChannelTransferUtil {

    /**
     * 暂时什么都不做
     * @param standardSubmit
     * @param channel
     * @return
     */
    public static Map transfer(StandardSubmit standardSubmit, Map channel){
      //do nothing
      return channel;
    }
}
