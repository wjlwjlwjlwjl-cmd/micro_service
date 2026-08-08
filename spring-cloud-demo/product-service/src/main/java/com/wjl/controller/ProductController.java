package com.wjl.controller;

import com.wjl.api.ProductApi;
import com.wjl.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import model.ProductInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RefreshScope
@RequestMapping("/product")
public class ProductController implements ProductApi{
    @Autowired
    ProductService productService;

    @RequestMapping("/get_num")
    public Integer getNum(Integer num){
        log.info(num + "");
        return num;
    }

    @RequestMapping("/test1")
    public String test1(@RequestParam("num1") Integer num1, @RequestParam("num2") Integer num2){
        return "first num: " + num1 + "second num: " + num2;
    }

    @RequestMapping("/test2")
    public String test2(ProductInfo productInfo){
        return "ProductInfo: " + productInfo;
    }

    @RequestMapping("/{id}")
    public ProductInfo selectProductById(@PathVariable("id") Integer id){
        log.info("get request: " + id);
        ProductInfo productInfo = productService.selectProductById(id);
        if(productInfo == null) log.warn("productInfo == null");
        return productInfo;
    }

    @RequestMapping("/test3")
    public String test3(@RequestBody ProductInfo productInfo){
        return "get body: " + productInfo;
    }

    @RequestMapping("/test4")
    public String test4(String username){
        return username;
    }
}
