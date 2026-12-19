package com.lego.yxl.enums;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * https://mp.weixin.qq.com/s/phxnDdSLLyrnedCpQFj2gA
 * https://mp.weixin.qq.com/s/_ceZdnj03PCS2hJ-22nymg
 */
@SpringBootApplication(
        scanBasePackages = {"com.lego.yxl.core.enums","com.lego.yxl.enums"}
)
@EnableJpaRepositories(basePackages = "com.lego.yxl.enums")
public class EnumsApplication {

    public static void main(String[] args) {
        SpringApplication.run(EnumsApplication.class);
    }

}
