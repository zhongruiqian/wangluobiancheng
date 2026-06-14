
package com.example.ecommerce.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.ecommerce.entity.Product;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface ProductMapper extends BaseMapper<Product> {
    @Select("SELECT * FROM product WHERE category = #{category}")
    List<Product> selectByCategory(@Param("category") String category);

    @Select("SELECT * FROM product WHERE name LIKE CONCAT('%', #{keyword}, '%')")
    List<Product> searchByName(@Param("keyword") String keyword);

    @Select("SELECT DISTINCT category FROM product WHERE status = 1")
    List<String> selectCategories();
}
