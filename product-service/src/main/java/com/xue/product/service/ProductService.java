package com.xue.product.service;

import com.xue.product.mapper.ProductMapper;
import com.xue.product.model.ProductInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    private ProductMapper productMapper;

    public ProductInfo getProductById(Integer productId) {
        return productMapper.selectProductById(productId);
    }
}
