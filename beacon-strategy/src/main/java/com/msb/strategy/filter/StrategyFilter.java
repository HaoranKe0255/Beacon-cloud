package com.msb.strategy.filter;

import com.msb.common.model.StandardSubmit;

public interface StrategyFilter {

    /**
     * 校验
     * @param submit
     */
    void strategy(StandardSubmit submit);
}
