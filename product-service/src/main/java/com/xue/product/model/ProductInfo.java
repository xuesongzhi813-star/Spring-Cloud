package com.xue.product.model;

import lombok.Data;

import java.util.Date;

@Data
public class ProductInfo {
    private Integer id;
    private String productName;
    private Long productPrice;
    private Integer state;
    private Date createTime;
    private Date updateTime;
}
