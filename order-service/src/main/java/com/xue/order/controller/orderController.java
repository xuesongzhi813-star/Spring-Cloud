package com.xue.order.controller;

import com.xue.order.model.orderInfo;
import com.xue.order.service.orderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/order")
@RestController
public class orderController {
    @Autowired
    private orderService orderservice;

    @RequestMapping("/{orderId}")
    public orderInfo select_order_id(@PathVariable("orderId") Integer orderId){
        return orderservice.getOrderById(orderId);
    }
}
