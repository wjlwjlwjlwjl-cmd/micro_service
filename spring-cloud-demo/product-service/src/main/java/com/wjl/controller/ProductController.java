package com.wjl.controller;

import com.wjl.entity.ProductInfo;
import com.wjl.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    ProductService productService;

    @RequestMapping("/{id}")
    ProductInfo selectProductById(@PathVariable("id") Integer id){
        return productService.selectProductById(id);
    }
}
