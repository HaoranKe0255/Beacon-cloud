package com.msb.api.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;
import java.util.Set;

@FeignClient(value = "beacon-cache")
public interface BeanconCacheClient {

    @GetMapping("/cache/hgetall/{key}")
    Map hGetAll(@PathVariable(value = "key") String key);


    @GetMapping("/cache/hget/{key}/{field}")
    Object hGet(@PathVariable(value = "key") String key, @PathVariable(value = "field") String field);

    @GetMapping("/cache/hget/{key}/{field}")
    String hGetString(@PathVariable(value = "key") String key, @PathVariable(value = "field") String field);


    @GetMapping("/cache/smember/{key}")
    Set<Map> sMember(@PathVariable(value = "key") String key);
}
