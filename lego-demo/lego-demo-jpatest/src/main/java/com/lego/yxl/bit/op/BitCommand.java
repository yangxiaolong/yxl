package com.lego.yxl.bit.op;

import lombok.Data;

@Data
public class BitCommand {

    private Boolean enableCache;
    private Boolean enableCacheSync;
    private Boolean enableExpireCheck;

}
