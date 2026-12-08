package com.xue.order.mapper;

import com.xue.order.model.orderInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface orderMapper {
    @Select("select * from order_detail where id=#{orderId}")
    orderInfo selectOrderById(Integer orderId);
}
