package com.wjl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer //开启 Eureka 服务注册
@SpringBootApplication
public class EurekaServiceApplication {
    public static void main(String[] args){
        SpringApplication.run(EurekaServiceApplication.class, args);
    }
}
