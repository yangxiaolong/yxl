package com.lego.yxl.jpatest.command;

import lombok.Data;

@Data
public class BitDemoCommand {

    private Long id;

    private Boolean enableCache;
    private Boolean enableCacheSync;
    private Boolean enableExpireCheck;
    private Boolean enableCheck32;

}
