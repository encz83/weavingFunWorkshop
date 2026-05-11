package com.wfw.ecommerce.order.service.impl;

import com.wfw.ecommerce.common.dto.ApiResponse;
import com.wfw.ecommerce.common.dto.PageResult;
import com.wfw.ecommerce.common.exception.BusinessException;
import com.wfw.ecommerce.order.dto.OrderCreateRequest;
import com.wfw.ecommerce.order.entity.Order;
import com.wfw.ecommerce.order.feign.ProductFeignClient;
import com.wfw.ecommerce.order.feign.dto.ProductView;
import com.wfw.ecommerce.order.mapper.OrderMapper;
import com.wfw.ecommerce.order.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {

    private static final DateTimeFormatter ORDER_NO_FMT =
            DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    private final OrderMapper orderMapper;
    private final ProductFeignClient productFeignClient;

    public OrderServiceImpl(OrderMapper orderMapper, ProductFeignClient productFeignClient) {
        this.orderMapper = orderMapper;
        this.productFeignClient = productFeignClient;
    }

    @Override
    @Transactional
    public Order create(OrderCreateRequest request) {
        ApiResponse<ProductView> resp;
        try {
            resp = productFeignClient.getById(request.getProductId());
        } catch (Exception ex) {
            throw new BusinessException(503, "商品服务不可用: " + ex.getMessage());
        }
        if (resp == null || resp.code() != 0 || resp.data() == null) {
            throw new BusinessException(404, "商品不存在: " + request.getProductId());
        }
        ProductView product = resp.data();
        if (product.getStatus() != null && product.getStatus() != 1) {
            throw new BusinessException(400, "商品已下架");
        }
        if (product.getStock() == null || product.getStock() < request.getQuantity()) {
            throw new BusinessException(409, "库存不足");
        }

        ApiResponse<Void> decResp;
        try {
            decResp = productFeignClient.decreaseStock(request.getProductId(), request.getQuantity());
        } catch (Exception ex) {
            throw new BusinessException(503, "扣减库存失败: " + ex.getMessage());
        }
        if (decResp == null || decResp.code() != 0) {
            throw new BusinessException(409,
                    decResp == null ? "扣减库存失败" : decResp.message());
        }

        Order order = new Order();
        order.setOrderNo(generateOrderNo());
        order.setUserId(request.getUserId());
        order.setProductId(product.getId());
        order.setProductName(product.getName());
        order.setQuantity(request.getQuantity());
        order.setUnitPrice(product.getPrice());
        order.setTotalAmount(product.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
        order.setStatus(0);
        orderMapper.insert(order);
        return order;
    }

    @Override
    public Order getById(Long id) {
        Order order = orderMapper.findById(id);
        if (order == null) {
            throw new BusinessException(404, "订单不存在: " + id);
        }
        return order;
    }

    @Override
    @Transactional
    public Order pay(Long id) {
        Order order = getById(id);
        if (order.getStatus() != 0) {
            throw new BusinessException(400, "订单状态不允许支付");
        }
        orderMapper.updateStatus(id, 1);
        return orderMapper.findById(id);
    }

    @Override
    @Transactional
    public Order cancel(Long id) {
        Order order = getById(id);
        if (order.getStatus() != 0) {
            throw new BusinessException(400, "只有待支付订单可以取消");
        }
        orderMapper.updateStatus(id, 2);
        return orderMapper.findById(id);
    }

    @Override
    public PageResult<Order> page(int page, int size, Long userId, Integer status) {
        int safePage = Math.max(page, 1);
        int safeSize = size <= 0 ? 10 : Math.min(size, 100);
        int offset = (safePage - 1) * safeSize;
        List<Order> records = orderMapper.findPage(offset, safeSize, userId, status);
        long total = orderMapper.count(userId, status);
        return PageResult.of(records, total, safePage, safeSize);
    }

    private String generateOrderNo() {
        return LocalDateTime.now().format(ORDER_NO_FMT)
                + UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
    }
}
