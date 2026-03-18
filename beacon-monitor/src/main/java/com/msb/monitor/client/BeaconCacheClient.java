package com.msb.monitor.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Map;
import java.util.Set;

/**
 * @author Haoran Ke -- Ryan
 */
@FeignClient(value = "beacon-cache")
public interface BeaconCacheClient {

    @GetMapping("/cache/hgetall/{key}")
    Map hGetAll(@PathVariable(value = "key") String key);


    @GetMapping("/cache/hget/{key}/{field}")
    Object hGet(@PathVariable(value = "key") String key, @PathVariable(value = "field") String field);

    @GetMapping("/cache/hget/{key}/{field}")
    String hGetString(@PathVariable(value = "key") String key, @PathVariable(value = "field") String field);


    @GetMapping("/cache/smember/{key}")
    Set<Map> sMember(@PathVariable(value = "key") String key);

    @PostMapping(value = "/cache/keys/{pattern}")
    Set<String> keys(@PathVariable String pattern);  //注意这里keys只能拿到key，而不带value

}
