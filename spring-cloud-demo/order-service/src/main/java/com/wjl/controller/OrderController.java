package com.wjl.controller;

import com.wjl.entity.OrderInfo;
import com.wjl.entity.ProductInfo;
import com.wjl.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
//import org.springframework.cloud.netflix.eureka.EurekaServiceInstance;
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
    @Value("${nacos.test.num:0}")
    Integer num;

    @RequestMapping("get_num")
    Integer getNum(){
        return num;
    }

    @RequestMapping("/{id}")
    OrderInfo selectOrderById(@PathVariable("id") Integer id){
        OrderInfo orderInfo = orderService.SelectOrderById(id);

        //非负载均衡
        /*List<ServiceInstance> servers = discoveryClient.getInstances("product-service");
        if(servers.isEmpty()){
            log.warn("no instance of product-service available");
            return null;
        }
        EurekaServiceInstance server = (EurekaServiceInstance)servers.get(0);
        String url = server.getUri() + "/product/" + orderInfo.getProductId();
        log.warn(url);*/
        //负载均衡，使用 Spring Cloud LoadBalancer，使用 service-name 代替 ip:port，会自动选择实例进行替换
        String url = "http://product-service/product/" + orderInfo.getProductId();

        ProductInfo productInfo = restTemplate.getForObject(url, ProductInfo.class);
        orderInfo.setProductInfo(productInfo);
        return orderInfo;
    }
}
