package com.msb.search.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SearchServiceTest {

    @Autowired
    private SearchService searchService;


    @Test
    public void index() throws IOException {
        searchService.index("sms_submit_log_2026", "2", "{\"clientId\":2}");
    }


}