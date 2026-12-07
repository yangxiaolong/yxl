package com.lego.yxl.jpatest.event.controller;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.concurrent.BasicThreadFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * @auther yangxiaolong
 * @create 2024/9/21
 */
@Slf4j
@Component
public class MyEventListener {

    @Bean
    public ExecutorService eventListenerExecutor() {
        BasicThreadFactory basicThreadFactory = new BasicThreadFactory.Builder()
                .namingPattern("event-Thread-%d")
                .daemon(true)
                .build();
        int maxSize = Runtime.getRuntime().availableProcessors() * 3;
        return new ThreadPoolExecutor(1, maxSize,
                60L, TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(),
                basicThreadFactory,
                new ThreadPoolExecutor.CallerRunsPolicy());
    }

    /**
     * 场景 1：@EventListener，无 @Async
     * 发布线程同步执行；事务中发布时在事务方法内执行，即使回滚也已执行。
     */
    @EventListener
    public void onApplicationEvent(MyEvent event) {
        log.info("[场景1] @EventListener 同步 | thread={} | txActive={} | message={}",
                Thread.currentThread().getName(),
                TransactionSynchronizationManager.isActualTransactionActive(),
                event.getMessage());
    }

    /**
     * 场景 2：@EventListener + @Async
     * 异步线程执行；与事务提交/回滚无关。
     */
    @EventListener
    @Async(value = "eventListenerExecutor")
    public void onApplicationEventAsync(MyEvent event) {
        log.info("[场景2] @EventListener + @Async | thread={} | txActive={} | message={}",
                Thread.currentThread().getName(),
                TransactionSynchronizationManager.isActualTransactionActive(),
                event.getMessage());
    }

    /**
     * 场景 3：@TransactionalEventListener，无 @Async
     * 事务提交后、发布线程同步执行；无事务或回滚时不执行。
     */
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleMyTransactionalEvent(MyTransactionalEvent event) {
        log.info("[场景3] @TransactionalEventListener 同步 | thread={} | phase=AFTER_COMMIT",
                Thread.currentThread().getName());
    }

    /**
     * 场景 4：@TransactionalEventListener + @Async
     * 事务提交后、异步线程执行；无事务或回滚时不执行。
     */
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Async(value = "eventListenerExecutor")
    public void handleMyTransactionalEventAsync(MyTransactionalEvent event) {
        log.info("[场景4] @TransactionalEventListener + @Async | thread={} | phase=AFTER_COMMIT",
                Thread.currentThread().getName());
    }

}