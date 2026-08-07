package com.wjl.config;

import com.netflix.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableLoadTimeWeaving;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class BeanConfig {
    @Bean
    @LoadBalanced // 通过 Spring Cloud Load Balancer 实现负载均衡
    RestTemplate getRestTemplate(){
        return new RestTemplate();
    }
}
