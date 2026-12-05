package com.lego.yxl.jpatest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * https://mp.weixin.qq.com/s/xBV89hIcs-MYzhH9zRtO2g
 */
@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.lego.yxl.jpatest.repository")
@EnableAsync
public class JpaTestApplication {

    public static void main(String[] args) {
        SpringApplication.run(JpaTestApplication.class, args);
    }

}
