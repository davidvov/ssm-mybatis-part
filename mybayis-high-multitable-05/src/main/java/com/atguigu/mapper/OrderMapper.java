package com.atguigu.mapper;

import com.atguigu.pojo.Order;

/**
 * 订单方法
 *
 * @author zlt
 * @date 2025-12-01
 */
public interface OrderMapper {
    Order selectOrderWithCustomer(Integer orderId);
}