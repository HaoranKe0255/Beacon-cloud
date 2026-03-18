package com.msb.test.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msb.test.client.CacheClient;
import com.msb.test.entity.ClientBusiness;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ClientBusinessMapperTest {

    @Autowired
    ClientBusinessMapper clientBusinessMapper;

    @Autowired
    CacheClient cacheClient;


    /**
     * 要求：
     * 客户信息采用hash结构
     * key:client_business:apikey
     * value:用户信息的json
     */

    @Test
    void testMethod() throws JsonProcessingException {
        //从mysql拿数据
        ClientBusiness cb = clientBusinessMapper.findById(1L);
        ObjectMapper om = new ObjectMapper();
        Map map = om.readValue(om.writeValueAsString(cb), Map.class);
        //用代理然后存入redis
        cacheClient.hmset("client_business:" + cb.getApikey(), map);
    }



}