package com.msb.strategy.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * @author Haoran Ke -- Ryan
 */
@Component
public class MobileOperatorUtil {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;


    private final String url1 = "https://cx.shouji.360.cn/phonearea.php?numer=";


    //把360返回来的json设定一些常量
    private final String CODE = "code";
    private final String DATA = "data";
    private final String PROVINCE = "province";
    private final String CITY = "city";
    private final String SP = "sp";


    private final String SPACE = " ";
    private final String SAPARATE = ",";




    /**
     * 根据手机号前7位，获取手机号信息
     * @param mobile
     * @return
     */
    public String getMobileInfoBy360(String mobile) {
        //1. 发送请求获取信息
        String url = url1;
        String mobileInfoJSON = restTemplate.getForObject(url + mobile, String.class);


        //2. 解析JSON
        //返回的数据大概是这样的
        //{"code":0,"data":{"province":"\u5929\u6d25","city":"","sp":"\u8054\u901a"}}
        Map map = null;
        try {
            map = objectMapper.readValue(mobileInfoJSON, Map.class);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        Integer code = (Integer)map.get(CODE);
        //判断code，不是0直接报错
        if (code != 0){
            return null;
        }

        Map<String,String> areaAndOperator = (Map<String, String>) map.get(DATA);
        String province = areaAndOperator.get(PROVINCE);
        String city = areaAndOperator.get(CITY);
        String sp = areaAndOperator.get(SP);


        //3. 封装成 省市,运营商 的格式，返回
        return province + SPACE + city + SPACE + sp;
    }
}
