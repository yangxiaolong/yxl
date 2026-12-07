package com.lego.yxl.jpatest.event.controller;

import com.lego.yxl.jpatest.repository.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * @auther yangxiaolong
 * @create 2024/9/21
 */
@Component
@Slf4j
public class MyEventPublisher {

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    public void publishEvent(String message) {
        MyEvent event = new MyEvent(message);
        log.info("publishEvent== " + Thread.currentThread().getName());
        eventPublisher.publishEvent(event);
    }

    public void publishTransactionalEvent(Optional<Order> optional) {
        MyTransactionalEvent myTransactionalEvent = new MyTransactionalEvent(optional);
        log.info("publishTransactionalEvent== " + Thread.currentThread().getName());
        eventPublisher.publishEvent(myTransactionalEvent);
    }

}