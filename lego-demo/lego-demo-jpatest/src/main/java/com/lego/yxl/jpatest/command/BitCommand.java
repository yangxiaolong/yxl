package com.lego.yxl.jpatest.command;

import lombok.Data;

@Data
public class BitCommand {

    private Long id;

    private Boolean enableCache;
    private Boolean enableCacheSync;
    private Boolean enableExpireCheck;

}
