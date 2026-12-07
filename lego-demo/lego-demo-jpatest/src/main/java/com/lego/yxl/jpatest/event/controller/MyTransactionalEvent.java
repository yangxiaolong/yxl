package com.lego.yxl.jpatest.event.controller;

import com.lego.yxl.jpatest.repository.Order;

import java.util.Optional;

/**
 * @auther yangxiaolong
 * @create 2024/9/21
 */
public class MyTransactionalEvent {

    private Optional<Order> optional;

    public MyTransactionalEvent( Optional<Order> optional) {
        this.optional = optional;
    }
}
