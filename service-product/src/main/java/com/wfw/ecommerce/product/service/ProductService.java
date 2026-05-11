package com.wfw.ecommerce.product.service;

import com.wfw.ecommerce.common.dto.PageResult;
import com.wfw.ecommerce.product.dto.ProductCreateRequest;
import com.wfw.ecommerce.product.dto.ProductUpdateRequest;
import com.wfw.ecommerce.product.entity.Product;

public interface ProductService {

    Product create(ProductCreateRequest request);

    Product update(Long id, ProductUpdateRequest request);

    void delete(Long id);

    Product getById(Long id);

    PageResult<Product> page(int page, int size, String keyword);

    void decreaseStock(Long id, int quantity);
}
