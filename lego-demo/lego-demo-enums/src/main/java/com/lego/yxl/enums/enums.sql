DROP TABLE IF EXISTS enums_demo;

CREATE TABLE enums_demo
(
    id          BIGINT PRIMARY KEY AUTO_INCREMENT,
    news_status INT NULL COMMENT 'com.lego.yxl.enums.controller.NewsStatus',
    vsn         int null
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4;


select *
from enums_demo;