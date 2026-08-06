package com.wjl.mapper;

import com.wjl.entity.OrderInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface OrderMapper {
    @Select("select* from order_detail where id=#{id}")
    OrderInfo selectByOrderId(Integer id);
}
