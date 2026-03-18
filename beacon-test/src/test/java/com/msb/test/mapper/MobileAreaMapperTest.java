package com.msb.test.mapper;

import com.msb.test.client.CacheClient;
import com.msb.test.entity.MobileArea;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class MobileAreaMapperTest {

    @Autowired
    private MobileAreaMapper mobileAreaMapper;

    @Autowired
    private CacheClient cacheClient;


    @Test
    public void findAll(){
        List<MobileArea> list = mobileAreaMapper.findAll();

        Map map = new HashMap(list.size());

        for (MobileArea mobileArea : list) {
            map.put("phase:" + mobileArea.getMobileNumber(), mobileArea.getMobileArea() + "," + mobileArea.getMobileType());
        }

        cacheClient.pipelineString(map);
    }


}