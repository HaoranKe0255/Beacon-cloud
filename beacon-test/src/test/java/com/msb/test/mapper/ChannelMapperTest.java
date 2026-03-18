package com.msb.test.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msb.test.client.CacheClient;
import com.msb.test.entity.Channel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;

@SpringBootTest
class ChannelMapperTest {

    @Autowired
    private ChannelMapper channelMapper;

    @Autowired
    private CacheClient cacheClient;

    @Test
    void findAll() throws JsonProcessingException {
        List<Channel> channelList = channelMapper.findAll();

        for (Channel channel : channelList) {

            ObjectMapper objectMapper = new ObjectMapper();
            Map map = objectMapper.readValue(objectMapper.writeValueAsString(channel), Map.class);
            cacheClient.hmset("channel:" + channel.getId(),map);
        }


    }




}