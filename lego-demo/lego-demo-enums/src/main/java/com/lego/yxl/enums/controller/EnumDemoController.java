package com.lego.yxl.enums.controller;

import com.lego.yxl.enums.repository.EnumsDemo;
import com.lego.yxl.enums.repository.EnumsDemoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/enumdemo")
public class EnumDemoController {

    @Autowired
    EnumsDemoRepository enumsDemoRepository;

    @PostMapping("/insert")
    @Transactional
    public EnumsDemo insert(@RequestBody NewsStatusRequestBody body) {
        EnumsDemo demo = EnumsDemo.create(body.getNewsStatus());
        enumsDemoRepository.save(demo);
        return enumsDemoRepository.findById(demo.getId()).orElse(null);
    }

}
