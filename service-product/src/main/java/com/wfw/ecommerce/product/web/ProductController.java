package com.wfw.ecommerce.product.web;

import com.wfw.ecommerce.common.dto.ApiResponse;
import com.wfw.ecommerce.common.dto.PageResult;
import com.wfw.ecommerce.product.dto.ProductCreateRequest;
import com.wfw.ecommerce.product.dto.ProductUpdateRequest;
import com.wfw.ecommerce.product.entity.Product;
import com.wfw.ecommerce.product.service.ProductService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ApiResponse<Product> create(@Valid @RequestBody ProductCreateRequest request) {
        return ApiResponse.ok(productService.create(request));
    }

    @PutMapping("/{id}")
    public ApiResponse<Product> update(@PathVariable Long id,
                                       @Valid @RequestBody ProductUpdateRequest request) {
        return ApiResponse.ok(productService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ApiResponse.ok();
    }

    @GetMapping("/{id}")
    public ApiResponse<Product> get(@PathVariable Long id) {
        return ApiResponse.ok(productService.getById(id));
    }

    @GetMapping
    public ApiResponse<PageResult<Product>> page(@RequestParam(defaultValue = "1") int page,
                                                 @RequestParam(defaultValue = "10") int size,
                                                 @RequestParam(required = false) String keyword) {
        return ApiResponse.ok(productService.page(page, size, keyword));
    }

    @PostMapping("/{id}/decrease-stock")
    public ApiResponse<Void> decreaseStock(@PathVariable Long id,
                                           @RequestParam int quantity) {
        productService.decreaseStock(id, quantity);
        return ApiResponse.ok();
    }
}
