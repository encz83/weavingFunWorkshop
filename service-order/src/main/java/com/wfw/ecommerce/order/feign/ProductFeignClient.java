package com.wfw.ecommerce.order.feign;

import com.wfw.ecommerce.common.dto.ApiResponse;
import com.wfw.ecommerce.order.feign.dto.ProductView;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "product-service", path = "/api/v1/products")
public interface ProductFeignClient {

    @GetMapping("/{id}")
    ApiResponse<ProductView> getById(@PathVariable("id") Long id);

    @PostMapping("/{id}/decrease-stock")
    ApiResponse<Void> decreaseStock(@PathVariable("id") Long id,
                                    @RequestParam("quantity") int quantity);
}
