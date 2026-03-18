package com.msb.test.mapper;

import com.msb.test.client.CacheClient;
import com.msb.test.entity.MobileBlack;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class MobileBlackMapperTest {

    @Autowired
    private MobileBlackMapper mobileBlackMapper;

    @Autowired
    private CacheClient cacheClient;

    @Test
    void findAll() {
        List<MobileBlack> mobileBlackList = mobileBlackMapper.findAll();

        for (MobileBlack mobileBlack : mobileBlackList) {
            if (mobileBlack.getClientId() == 0) {
                //clientId = 0 就是平台级别的黑名单  black:手机号  作为key 存入redis
                cacheClient.set("black:" + mobileBlack.getBlackNumber(),"1");
            } else {
                //客户级别的黑名单， black:clientId:手机号  作为key
                cacheClient.set("black:" + mobileBlack.getClientId() + ":" + mobileBlack.getBlackNumber(),"1");
            }
        }


    }




}