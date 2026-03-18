package com.msb.test.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msb.test.client.CacheClient;
import com.msb.test.entity.ClientSign;
import org.checkerframework.checker.units.qual.A;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ClientSignMapperTest {

    @Autowired
    ClientSignMapper clientSignMapper;

    @Autowired
    CacheClient cacheClient;
    @Autowired
    private ObjectMapper objectMapper;


    @Test
    public void clientSignMapperTest(){
        //mapper取数据
        List<ClientSign> list = clientSignMapper.findByClientId(1L);

        for (ClientSign clientSign : list) {
            System.out.println(clientSign);
        }

        ObjectMapper om = new ObjectMapper();
        List<Map> value = list.stream().map(cs -> {
            try {
                return objectMapper.readValue(objectMapper.writeValueAsString(cs), Map.class);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
                return null;
            }
        }).collect(Collectors.toList());


        cacheClient.sadd("client_sign:1",value.toArray(new Map[]{}));
    }



}