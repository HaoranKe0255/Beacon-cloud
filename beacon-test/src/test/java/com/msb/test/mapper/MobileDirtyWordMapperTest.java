package com.msb.test.mapper;

import com.msb.test.client.CacheClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MobileDirtyWordMapperTest {

    @Autowired
    private MobileDirtyWordMapper  mapper;

    @Autowired
    private CacheClient cacheClient;

    @Test
    void findDirtyWord() {
        List<String> dirtyWord = mapper.findDirtyWord();

        cacheClient.saddStr("dirty_word", dirtyWord.toArray(new String[]{}));
    }
}