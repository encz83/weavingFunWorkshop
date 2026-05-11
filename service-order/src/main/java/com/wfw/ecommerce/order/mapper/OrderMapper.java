package com.wfw.ecommerce.order.mapper;

import com.wfw.ecommerce.order.entity.Order;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface OrderMapper {

    int insert(Order order);

    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    Order findById(@Param("id") Long id);

    Order findByOrderNo(@Param("orderNo") String orderNo);

    List<Order> findPage(@Param("offset") int offset,
                         @Param("size") int size,
                         @Param("userId") Long userId,
                         @Param("status") Integer status);

    long count(@Param("userId") Long userId, @Param("status") Integer status);
}
