package com.msb.test.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msb.test.client.CacheClient;
import com.msb.test.entity.Channel;
import com.msb.test.entity.ClientChannel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;

@SpringBootTest
class ClientChannelMapperTest {

    @Autowired
    private ClientChannelMapper clientChannelMapper;

    @Autowired
    private CacheClient cacheClient;

    @Test
    void findAll() throws JsonProcessingException {
        List<ClientChannel> clientChannelList = clientChannelMapper.findAll();

        for (ClientChannel clientChannel : clientChannelList) {

            ObjectMapper objectMapper = new ObjectMapper();
            Map map = objectMapper.readValue(objectMapper.writeValueAsString(clientChannel), Map.class);
            cacheClient.sadd("client_channel:" + clientChannel.getClientId(),map);
        }


    }




}