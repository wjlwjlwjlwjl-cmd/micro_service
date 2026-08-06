package com.wjl.controller;

import com.wjl.entity.OrderInfo;
import com.wjl.entity.ProductInfo;
import com.wjl.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.netflix.eureka.EurekaServiceInstance;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    OrderService orderService;
    @Autowired
    RestTemplate restTemplate;
    @Autowired
    DiscoveryClient discoveryClient;

    @RequestMapping("/{id}")
    OrderInfo selectOrderById(@PathVariable("id") Integer id){
        OrderInfo orderInfo = orderService.SelectOrderById(id);

        List<ServiceInstance> servers = discoveryClient.getInstances("product-service");
        EurekaServiceInstance server = (EurekaServiceInstance)servers.get(0);
        String url = server.getUri() + "/product/" + orderInfo.getProductId();
        log.warn(url);

        ProductInfo productInfo = restTemplate.getForObject(url, ProductInfo.class);
        orderInfo.setProductInfo(productInfo);
        return orderInfo;
    }
}
