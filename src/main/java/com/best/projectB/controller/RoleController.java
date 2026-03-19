package com.best.projectB.controller;


import com.best.projectB.entity.UserRole;
import com.best.projectB.service.RoleService;
import com.best.projectB.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RoleController {



    @Autowired
    private RoleService service;


    @GetMapping("role/all")
    public List<UserRole> roleList() {
        return service.getRoles();
    }

    @PostMapping("role/create")
    public Result<String> create(@RequestBody UserRole userRole) {
        service.createRole(userRole);
        return new Result<>("创建成功！");
    }

    @PostMapping("role/update")
    public Result<String> update(@RequestBody UserRole userRole) {
        service.updateRole(userRole);
        return new Result<>("更新成功！");
    }

    @DeleteMapping("role/delete")
    public Result<String> deleteById(@RequestParam Long id) {
        service.deleteById(id);
        return new Result<>("删除成功！");
    }



}
