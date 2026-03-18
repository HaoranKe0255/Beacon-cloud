package com.msb.api.filter;

import com.msb.common.model.StandardSubmit;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
class CheckFilterContextTest {

    @Autowired
    private CheckFilterContext checkFilterContext;

    @Test
    public void test() {
        StandardSubmit submit = new StandardSubmit();
        checkFilterContext.check(submit);
    }

}