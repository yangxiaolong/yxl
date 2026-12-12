package com.lego.yxl.jpatest.controller;

import com.lego.yxl.jpatest.command.BitCommand;
import com.lego.yxl.jpatest.repository.Bit;
import com.lego.yxl.jpatest.repository.BitRepository;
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
    BitRepository bitRepository;

    @PostMapping("/create")
    public Bit create(@RequestBody BitCommand command) {
        Bit bit = Bit.create(command);
        bitRepository.save(bit);
        return bit;
    }

    @SneakyThrows
    @PostMapping("/update")
    public Bit update(@RequestBody BitCommand command) {
        Long id = command.getId();
        Bit bit = bitRepository.findById(id).orElseThrow(() -> new Exception("not exist"));
        bit.initSwitch(command);
//        bitRepository.save(bit);
        return bit;
    }

}