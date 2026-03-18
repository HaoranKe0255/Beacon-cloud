package com.msb.api.filter;

import com.msb.common.model.StandardSubmit;

/**
 * @author Haoran Ke -- Ryan
 * 用来做策略模式的父接口
 */

public interface CheckFilter {

    /**
     * 校验
     * @param submit
     */
    void check(StandardSubmit submit);
}
