package com.wjl.config;

import com.netflix.discovery.DiscoveryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class BeanConfig {
    @Bean
    RestTemplate getRestTemplate(){
        return new RestTemplate();
    }
}
