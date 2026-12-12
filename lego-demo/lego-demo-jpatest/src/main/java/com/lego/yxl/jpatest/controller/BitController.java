package com.lego.yxl.jpatest.controller;

import com.lego.yxl.jpatest.command.BitDemoCommand;
import com.lego.yxl.jpatest.repository.BitDemo;
import com.lego.yxl.jpatest.repository.BitDemoRepository;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 结合 Bit 的 switches 字段，演示 IntMaskOp 对位运算的封装。
 * 一个 int 字段就能承载多个布尔开关，避免表结构随着开关增加而不断加列。
 */
@RestController
@RequestMapping("/bit")
@Transactional
public class BitController {

    @Autowired
    BitDemoRepository bitDemoRepository;

    @PostMapping("/create")
    public BitDemo create(@RequestBody BitDemoCommand command) {
        BitDemo bitDemo = BitDemo.create(command);
        bitDemoRepository.save(bitDemo);
        return bitDemo;
    }

    @SneakyThrows
    @PostMapping("/update")
    public BitDemo update(@RequestBody BitDemoCommand command) {
        Long id = command.getId();
        BitDemo bitDemo = bitDemoRepository.findById(id).orElseThrow(() -> new Exception("not exist"));
        bitDemo.updateSwitches(command);
//        bitDemoRepository.save(bitDemo);//可写可不写
        return bitDemo;
    }

}