package com.wjl.service;

import com.wjl.entity.OrderInfo;
import com.wjl.mapper.OrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    OrderMapper orderMapper;

    public OrderInfo SelectOrderById(Integer id){
        return orderMapper.selectByOrderId(id);
    }
}