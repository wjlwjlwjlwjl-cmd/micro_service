package com.wjl.api;

import model.ProductInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(path="/product", name="product-service")
public interface ProductApi {
    @RequestMapping("/get_num")
    public Integer getNum(Integer num);

    @RequestMapping("/test1")
    public String test1(@RequestParam("num1") Integer num1, @RequestParam("num2") Integer num2);

    @RequestMapping("/test2")
    public String test2(@SpringQueryMap ProductInfo productInfo);

    @RequestMapping("/{id}")
    public ProductInfo selectProductById(@PathVariable("id") Integer id);

    @RequestMapping("/test3")
    public String test3(@RequestBody ProductInfo productInfo);
}
