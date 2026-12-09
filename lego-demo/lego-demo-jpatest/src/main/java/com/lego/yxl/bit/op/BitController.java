package com.lego.yxl.bit.op;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 结合 BitPO 的 switches 字段，演示 IntMaskOp 对位运算的封装。
 * 一个 int 字段就能承载多个布尔开关，避免表结构随着开关增加而不断加列。
 */
@RestController
@RequestMapping("/bit")
public class BitController {

    @PostMapping("/create")
    public BitPO createTinyUrlSwitch(@RequestBody BitCommand command) {
        BitPO bitPO = new BitPO();
        bitPO.init(command);
        return bitPO;
    }
}