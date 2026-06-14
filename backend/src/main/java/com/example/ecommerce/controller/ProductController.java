
package com.example.ecommerce.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.ecommerce.common.Result;
import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.service.ProductService;
import javax.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/add")
    public Result<Product> addProduct(@Valid @RequestBody ProductDTO dto) {
        Product product = productService.addProduct(dto);
        return Result.success("添加成功", product);
    }

    @PutMapping("/update/{id}")
    public Result<Product> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductDTO dto) {
        Product product = productService.updateProduct(id, dto);
        return Result.success("更新成功", product);
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return Result.success(null);
    }

    @GetMapping("/query")
    public Result<IPage<Product>> queryProducts(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category) {
        Page<Product> page = new Page<>(pageNum, pageSize);
        IPage<Product> result = productService.queryProducts(page, keyword, category);
        return Result.success(result);
    }

    @GetMapping("/query/{id}")
    public Result<Product> getProductById(@PathVariable Long id) {
        Product product = productService.getById(id);
        if (product == null) {
            return Result.error(404, "商品不存在");
        }
        return Result.success(product);
    }

    @GetMapping("/category/{category}")
    public Result<List<Product>> getProductsByCategory(@PathVariable String category) {
        List<Product> products = productService.getProductsByCategory(category);
        return Result.success(products);
    }

    @GetMapping("/categories")
    public Result<List<String>> getCategories() {
        List<String> categories = productService.getCategories();
        return Result.success(categories);
    }

    @GetMapping("/search")
    public Result<List<Product>> searchProducts(@RequestParam String keyword) {
        List<Product> products = productService.searchProducts(keyword);
        return Result.success(products);
    }
}
