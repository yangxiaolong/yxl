package com.lego.yxl.jpatest.event.controller;

import com.lego.yxl.jpatest.repository.Order;
import com.lego.yxl.jpatest.repository.OrderCommandRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

/**
 * @auther yangxiaolong
 * @create 2024/9/21
 */
@RestController
@RequestMapping()
@Slf4j
public class EventController {

    @Autowired
    MyEventPublisher myEventPublisher;

    @Autowired
    OrderCommandRepository repository;

    /**
     * 场景 1 / 2：无事务发布普通事件
     * - @EventListener          -> 发布线程同步执行
     * - @EventListener + @Async -> 异步线程执行
     */
    @GetMapping("/publishEvent")
    public void publishEvent() {
        myEventPublisher.publishEvent("hello world!");
    }

    /**
     * 场景 3 / 4 的反例：没有事务时发布事务事件
     * @TransactionalEventListener 默认 fallbackExecution = false，因此不会执行
     */
    @GetMapping("/publishTransactionalEventWithoutTx")
    public void publishTransactionalEventWithoutTx() {
        myEventPublisher.publishTransactionalEvent(repository.findById(20L));
    }

    /**
     * 场景 1 / 2 / 3 / 4：事务提交
     * - 普通事件：事务方法内立即触发
     * - 事务事件：事务提交成功后触发
     */
    @GetMapping("/myTransactionalEvent")
    @Transactional
    public void myTransactionalEvent() {
        publishEvents();
        log.info("事务即将提交");
    }

    /**
     * 回滚场景：事务回滚
     * - 普通事件：已经触发，无法撤回
     * - 事务事件：回滚后不触发
     */
    @GetMapping("/myTransactionalEventRollback")
    @Transactional
    public void myTransactionalEventRollback() {
        publishEvents();
        TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        log.info("事务已标记回滚，@TransactionalEventListener 不会执行");
    }

    private void publishEvents() {
        Optional<Order> optional = repository.findById(20L);

        log.info("发布普通事件，thread={}", Thread.currentThread().getName());
        myEventPublisher.publishEvent("12121");

        log.info("发布事务事件，thread={}", Thread.currentThread().getName());
        myEventPublisher.publishTransactionalEvent(optional);
    }

}
