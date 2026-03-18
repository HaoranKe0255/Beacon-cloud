package com.msb.search;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * @author Haoran Ke -- Ryan
 */
@SpringBootApplication
@EnableDiscoveryClient
public class SearchStarterApp {
    public static void main(String[] args) {
        SpringApplication.run(SearchStarterApp.class, args);
    }
}
