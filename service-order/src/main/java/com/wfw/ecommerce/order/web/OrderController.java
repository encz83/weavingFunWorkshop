package com.wfw.ecommerce.order.web;

import com.wfw.ecommerce.common.dto.ApiResponse;
import com.wfw.ecommerce.common.dto.PageResult;
import com.wfw.ecommerce.order.dto.OrderCreateRequest;
import com.wfw.ecommerce.order.entity.Order;
import com.wfw.ecommerce.order.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ApiResponse<Order> create(@Valid @RequestBody OrderCreateRequest request) {
        return ApiResponse.ok(orderService.create(request));
    }

    @GetMapping("/{id}")
    public ApiResponse<Order> get(@PathVariable Long id) {
        return ApiResponse.ok(orderService.getById(id));
    }

    @PostMapping("/{id}/pay")
    public ApiResponse<Order> pay(@PathVariable Long id) {
        return ApiResponse.ok(orderService.pay(id));
    }

    @PostMapping("/{id}/cancel")
    public ApiResponse<Order> cancel(@PathVariable Long id) {
        return ApiResponse.ok(orderService.cancel(id));
    }

    @GetMapping
    public ApiResponse<PageResult<Order>> page(@RequestParam(defaultValue = "1") int page,
                                               @RequestParam(defaultValue = "10") int size,
                                               @RequestParam(required = false) Long userId,
                                               @RequestParam(required = false) Integer status) {
        return ApiResponse.ok(orderService.page(page, size, userId, status));
    }
}
