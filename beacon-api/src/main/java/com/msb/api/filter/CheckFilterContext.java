package com.msb.api.filter;

import com.msb.common.model.StandardSubmit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * @author Haoran Ke -- Ryan
 */
@Component
public class CheckFilterContext {


    //spring 的 ioc 会将对象全部都放到map集合中
    //基于 4.x 中spring提供的泛型注解，基于map只拿到需要的类型对象即可
    @Autowired
    private Map<String,CheckFilter> checkFiltersMap;


    @Value("${filters:apikey,ip,sign,template,mobile,fee}")
    private String filters;

    /**
     * 当前check方法用于管理校验链的顺序
     */
    public void check(StandardSubmit submit){
        //1. 将获取到的filters基于逗号做切分
        String[] filterArray = filters.split(",");
        //2. 遍历数组
        for (String filter : filterArray) {
            CheckFilter checkFilter = checkFiltersMap.get(filter);
            checkFilter.check(submit);
        }
    }

}
