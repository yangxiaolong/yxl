package com.lego.yxl.faultrecovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.retry.annotation.EnableRetry;

/**
 * https://mp.weixin.qq.com/s/2TPTCvaL7e-AKWisNybadw
 */
@SpringBootApplication(
        exclude = DataSourceAutoConfiguration.class,
        scanBasePackages = {"com.lego.yxl.core.faultrecovery", "com.lego.yxl.faultrecovery"})
@EnableRetry
public class SmartFaultApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartFaultApplication.class, args);
    }

}
