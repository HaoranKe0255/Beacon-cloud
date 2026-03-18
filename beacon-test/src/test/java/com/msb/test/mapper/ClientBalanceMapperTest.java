package com.msb.test.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msb.test.client.CacheClient;
import com.msb.test.entity.ClientBalance;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ClientBalanceMapperTest {

    @Autowired
    ClientBalanceMapper clientBalanceMapper;

    @Autowired
    CacheClient cacheClient;

    @Test
    void findByClientId() throws JsonProcessingException {
        ClientBalance clientBalance = clientBalanceMapper.findByClientId(1L);
        System.out.println(clientBalance);

        ObjectMapper objectMapper = new ObjectMapper();
        Map map = objectMapper.readValue(objectMapper.writeValueAsString(clientBalance), Map.class);
        cacheClient.hmset("client_balance:1", map);
    }
}