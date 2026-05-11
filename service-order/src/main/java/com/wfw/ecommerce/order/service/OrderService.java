package com.wfw.ecommerce.order.service;

import com.wfw.ecommerce.common.dto.PageResult;
import com.wfw.ecommerce.order.dto.OrderCreateRequest;
import com.wfw.ecommerce.order.entity.Order;

public interface OrderService {

    Order create(OrderCreateRequest request);

    Order getById(Long id);

    Order pay(Long id);

    Order cancel(Long id);

    PageResult<Order> page(int page, int size, Long userId, Integer status);
}
