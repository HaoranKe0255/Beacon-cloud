package com.msb.test.mapper;

import com.msb.test.client.CacheClient;
import com.msb.test.entity.MobileBlack;
import com.msb.test.entity.MobileTransfer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class MobileTransferMapperTest {

    @Autowired
    private MobileTransferMapper mobileTransferMapper;

    @Autowired
    private CacheClient cacheClient;

    @Test
    void findAll() {
        List<MobileTransfer> list = mobileTransferMapper.findAll();

        for (MobileTransfer mobileTransfer : list) {
            cacheClient.set("transfer:" + mobileTransfer.getTransferNumber(), mobileTransfer.getNowIsp());
        }

    }




}