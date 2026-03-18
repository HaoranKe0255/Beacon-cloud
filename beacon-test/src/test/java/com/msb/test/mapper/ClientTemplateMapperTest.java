package com.msb.test.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msb.test.client.CacheClient;
import com.msb.test.entity.ClientSign;
import com.msb.test.entity.ClientTemplate;
import org.checkerframework.checker.units.qual.A;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ClientTemplateMapperTest {


    @Autowired
    private ClientTemplateMapper clientTemplateMapper;

    @Autowired
    private CacheClient cacheClient;

    @Test
    void findBySignId() {
        List<ClientTemplate> ct1 = clientTemplateMapper.findBySignId(15L);
        List<ClientTemplate> ct2 = clientTemplateMapper.findBySignId(24L);


        for (ClientTemplate clientTemplate : ct1) {
            System.out.println(clientTemplate);
        }

        //现有库没有数据
        System.out.println(ct2);

        //工具类
        ObjectMapper objectMapper = new ObjectMapper();

        //把对象list变成maplist
        List<Map> value = ct1.stream().map(ct -> {
            try {
                return objectMapper.readValue(objectMapper.writeValueAsString(ct), Map.class);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
                return null;
            }
        }).collect(Collectors.toList());

        //这里在把maplist变成map数组，因为方法需要的是可变参数，本质上就是数组
        cacheClient.sadd("client_template:15",value.toArray(new Map[]{}));
    }
}