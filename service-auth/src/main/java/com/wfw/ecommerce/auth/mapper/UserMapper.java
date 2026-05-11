package com.wfw.ecommerce.auth.mapper;

import com.wfw.ecommerce.auth.entity.User;
import org.apache.ibatis.annotations.Param;

public interface UserMapper {

    int insert(User user);

    User findById(@Param("id") Long id);

    User findByUsername(@Param("username") String username);
}
