package com.best.projectB.controller;


import com.best.projectB.dto.FPVDto;
import com.best.projectB.dto.FPVEditDto;
import com.best.projectB.dto.User;
import com.best.projectB.entity.FPV;
import com.best.projectB.service.FPVService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class HelloWorldController {

    @Autowired
    private FPVService service;

    @GetMapping("hello")
    public Map<String,String> getHello() {
        return Map.of("a","b");
    }

    @GetMapping("fpvs")
    public List<FPVEditDto> getFPVs() {
        return service.getFPVs();
    }

    @GetMapping("fpv/id")
    public FPV getFPVById(@RequestParam Long id) {
        return service.getFPVById(id);
    }

    @PostMapping("fpv/create")
    public String createFPV(@RequestBody FPVDto dto) {
        return service.createFPV(dto);
    }

    @PutMapping("fpv/edit")
    public String updateFPVById(@RequestBody FPVEditDto dto) {
        return service.updateFPV(dto);
    }
    @GetMapping("fpv/one")
    @CrossOrigin(origins = "*")
    public FPV findOneById(@RequestParam Long id) {
        return service.findOneById(id);
    }

    @PostMapping("login")
    public Map<String,String> login(@RequestBody User user) {
        return Map.of("a","token");
    }

    @GetMapping("fpv/all")
    public List<FPV> getAll() {
        return service.selectAll();
    }

    @GetMapping("fpv/one/id")
    public FPV getAll(@RequestParam Long id) {
        return service.selectOneById(id);
    }

    @PutMapping("fpv/edit/id")
    public int edit(@RequestBody FPV fpv){
        return service.updateNameById(fpv);
    }
}
