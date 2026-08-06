package com.wjl.controller;

import com.wjl.entity.OrderInfo;
import com.wjl.entity.ProductInfo;
import com.wjl.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    OrderService orderService;
    @Autowired
    RestTemplate restTemplate;

    @RequestMapping("/{id}")
    OrderInfo selectOrderById(@PathVariable("id") Integer id){
        OrderInfo orderInfo = orderService.SelectOrderById(id);
        ProductInfo productInfo = restTemplate.getForObject("http://localhost:8081/product/" + orderInfo.getProductId(), ProductInfo.class);
        orderInfo.setProductInfo(productInfo);
        return orderInfo;
    }
}
