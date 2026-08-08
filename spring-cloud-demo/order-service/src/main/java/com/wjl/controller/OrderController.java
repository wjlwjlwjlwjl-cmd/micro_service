package com.wjl.controller;

import com.wjl.api.ProductApi;
import com.wjl.entity.OrderInfo;
import com.wjl.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import model.ProductInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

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
    @Autowired
    ProductApi productApi;

    @RequestMapping("get_num")
    Integer getNum(Integer num){
        log.info(num + "");
        return productApi.getNum(num);
    }

    //传递多个参数
    @RequestMapping("/test1")
    String test1(Integer num1, Integer num2){
        return productApi.test1(num1, num2);
    }

    //传递对象
    @RequestMapping("/test2")
    String test2(@RequestParam("id") Integer id){
        OrderInfo orderInfo = orderService.SelectOrderById(id);
        ProductInfo productInfo = productApi.selectProductById(orderInfo.getProductId());
        if(productInfo == null) return "no productInfo";
        return productApi.test2(productInfo);
    }

    //传递JSON
    @RequestMapping("/test3")
    public String test3(@RequestBody ProductInfo productInfo){
        return productApi.test3(productInfo);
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

        //负载均衡，使用 Spring Cloud LoadBalancer 进行负载均衡，与使用的具体反向代理无关，使用 service-name 代替 ip:port，会自动选择实例进行替换
        //String url = "http://product-service/product/" + orderInfo.getProductId();
        //ProductInfo productInfo = restTemplate.getForObject(url, ProductInfo.class);

        //使用 OpenFeign 进行远程调用
        ProductInfo productInfo = productApi.selectProductById(orderInfo.getProductId());

        orderInfo.setProductInfo(productInfo);
        return orderInfo;
    }
}
