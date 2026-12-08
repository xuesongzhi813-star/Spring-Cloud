package com.xue.order.model;

import lombok.Data;

import java.util.Date;

@Data
public class orderInfo {
    private Integer id;
    private Integer userId;
    private Integer productId;
    private Integer num;
    private Integer price;
    private Integer delete_flag;
    private Date createTime;
    private Date updateTime;
    private ProductInfo productInfo;
}
