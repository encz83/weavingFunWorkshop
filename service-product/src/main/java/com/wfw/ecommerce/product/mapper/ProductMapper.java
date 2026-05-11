package com.wfw.ecommerce.product.mapper;

import com.wfw.ecommerce.product.entity.Product;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ProductMapper {

    int insert(Product product);

    int update(Product product);

    int deleteById(@Param("id") Long id);

    Product findById(@Param("id") Long id);

    List<Product> findPage(@Param("offset") int offset,
                           @Param("size") int size,
                           @Param("keyword") String keyword);

    long count(@Param("keyword") String keyword);

    int decreaseStock(@Param("id") Long id, @Param("quantity") int quantity);
}
