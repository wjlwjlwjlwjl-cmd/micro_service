package com.wjl.controller;

import com.wjl.entity.ProductInfo;
import com.wjl.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    ProductService productService;

    @RequestMapping("/{id}")
    ProductInfo selectProductById(@PathVariable("id") Integer id){
        log.info("get request: " + id);
        return productService.selectProductById(id);
    }
}
