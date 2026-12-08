package com.xue.product.controller;

import com.xue.product.model.ProductInfo;
import com.xue.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/product")
@RestController
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("/{productId}")
    public ProductInfo selectProductById(@PathVariable("productId") Integer productId) {
        return productService.getProductById(productId);
    }
}
