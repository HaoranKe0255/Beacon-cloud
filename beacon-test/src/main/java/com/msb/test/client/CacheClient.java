package com.msb.test.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


import java.util.Map;

@FeignClient(value = "beacon-cache")
public interface CacheClient {

    @PostMapping("/cache/hmset/{key}")
    void hmset(@PathVariable(value = "key") String key, @RequestBody Map<String, Object> map);


    @PostMapping("/cache/set/{key}")
    void set(@PathVariable(value = "key") String key, @RequestParam(value = "value") Object value);

    @PostMapping("/cache/sadd/{key}")
    void sadd(@PathVariable(value = "key") String key, @RequestBody Map<String, Object>... value);

    @PostMapping("/cache/pipeline/string")
    void pipelineString(@RequestBody Map<String, String> map);

    @PostMapping("/cache/saddstr/{key}")
    void saddStr(@PathVariable(value = "key") String key, @RequestBody String... value);

}
