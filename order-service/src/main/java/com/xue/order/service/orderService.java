package com.xue.order.service;

import com.xue.order.mapper.orderMapper;
import com.xue.order.model.ProductInfo;
import com.xue.order.model.orderInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class orderService {
    @Autowired
    private orderMapper ordermapper;

    @Autowired
    private RestTemplate restTemplate;
    public orderInfo getOrderById(Integer orderId){
        /**
         * 构建起两个“服务”之间的HTTP访问通信：
         * 技术：RestTemplate：
         */
        orderInfo orderinfo = ordermapper.selectOrderById(orderId);
        String url="http://product-service/product/"+orderinfo.getProductId();
        ProductInfo productInfo = restTemplate.getForObject(url, ProductInfo.class);
        orderinfo.setProductInfo(productInfo);
        return orderinfo;
    }
}
