
package com.example.ecommerce.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.ecommerce.entity.CartItem;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface CartItemMapper extends BaseMapper<CartItem> {
    @Select("SELECT * FROM cart_item WHERE user_id = #{userId}")
    List<CartItem> selectByUserId(@Param("userId") Long userId);
}
