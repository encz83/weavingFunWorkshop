package com.wfw.ecommerce.product.service.impl;

import com.wfw.ecommerce.common.dto.PageResult;
import com.wfw.ecommerce.common.exception.BusinessException;
import com.wfw.ecommerce.product.dto.ProductCreateRequest;
import com.wfw.ecommerce.product.dto.ProductUpdateRequest;
import com.wfw.ecommerce.product.entity.Product;
import com.wfw.ecommerce.product.mapper.ProductMapper;
import com.wfw.ecommerce.product.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductMapper productMapper) {
        this.productMapper = productMapper;
    }

    @Override
    @Transactional
    public Product create(ProductCreateRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setStatus(1);
        productMapper.insert(product);
        return product;
    }

    @Override
    @Transactional
    public Product update(Long id, ProductUpdateRequest request) {
        Product existing = productMapper.findById(id);
        if (existing == null) {
            throw new BusinessException(404, "商品不存在: " + id);
        }
        Product product = new Product();
        product.setId(id);
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setStatus(request.getStatus());
        productMapper.update(product);
        return productMapper.findById(id);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (productMapper.findById(id) == null) {
            throw new BusinessException(404, "商品不存在: " + id);
        }
        productMapper.deleteById(id);
    }

    @Override
    public Product getById(Long id) {
        Product product = productMapper.findById(id);
        if (product == null) {
            throw new BusinessException(404, "商品不存在: " + id);
        }
        return product;
    }

    @Override
    public PageResult<Product> page(int page, int size, String keyword) {
        int safePage = Math.max(page, 1);
        int safeSize = size <= 0 ? 10 : Math.min(size, 100);
        int offset = (safePage - 1) * safeSize;
        List<Product> records = productMapper.findPage(offset, safeSize, keyword);
        long total = productMapper.count(keyword);
        return PageResult.of(records, total, safePage, safeSize);
    }

    @Override
    @Transactional
    public void decreaseStock(Long id, int quantity) {
        if (quantity <= 0) {
            throw new BusinessException("扣减数量必须大于 0");
        }
        int rows = productMapper.decreaseStock(id, quantity);
        if (rows == 0) {
            throw new BusinessException(409, "库存不足或商品不存在: " + id);
        }
    }
}
