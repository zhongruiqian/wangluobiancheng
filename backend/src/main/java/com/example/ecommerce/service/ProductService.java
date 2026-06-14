
package com.example.ecommerce.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.entity.Product;

import java.util.List;

public interface ProductService {
    Product addProduct(ProductDTO dto);
    Product updateProduct(Long id, ProductDTO dto);
    void deleteProduct(Long id);
    Product getProductById(Long id);
    Product getById(Long id);
    IPage<Product> getProducts(Page<Product> page);
    IPage<Product> queryProducts(Page<Product> page, String keyword, String category);
    List<Product> getProductsByCategory(String category);
    List<Product> searchProducts(String keyword);
    List<String> getCategories();
}
