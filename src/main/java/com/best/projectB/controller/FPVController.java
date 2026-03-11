package com.best.projectB.controller;


import com.best.projectB.dto.FPVDto;
import com.best.projectB.dto.FPVEditDto;
import com.best.projectB.entity.FPV;
import com.best.projectB.exception.FPVNotFoundException;
import com.best.projectB.service.FPVService;
import com.best.projectB.utils.JsonResponse;

import com.best.projectB.utils.JwtUtil;
import com.best.projectB.utils.UserContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController

public class FPVController {

    @Autowired
    private FPVService service;

    @Autowired
    JwtUtil jwtUtil;

    @GetMapping("hello")
    public Map<String,String> getHello() {
        Map<String,String> map = new HashMap<>();
        map.put("bbb","helloWorld");
        return map;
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
    public JsonResponse<String> createFPV(@RequestBody FPVDto dto) {
         return new JsonResponse().OK(() -> service.createFPV(dto));
    }

    @PutMapping("fpv/edit")
    public String updateFPVById(@RequestBody FPVEditDto dto) {
        return service.updateFPV(dto);
    }
    @GetMapping("fpv/one")
    @CrossOrigin(origins = "*")
    public FPV findOneById(@RequestParam Long id) {
        return service.getFPVById(id);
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


    @GetMapping("get/fpv")
    public String getFPV(@RequestParam Long id) {
        if(id ==1) {
            throw new FPVNotFoundException("fpv 丢失");
        }
        return "hello";
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        String fileName = StringUtils.cleanPath(file.getOriginalFilename()); // 获取文件名，并清理文件名以防止安全问题（如路径穿越）
        try {
            Path path = Paths.get("" + fileName);
            Files.createDirectories(path.getParent()); // 确保父目录存在
            Files.copy(file.getInputStream(), path, java.nio.file.StandardCopyOption.REPLACE_EXISTING); // 替换现有文件（如果有）
            return ResponseEntity.ok("File uploaded successfully: " + fileName); // 返回成功消息
        } catch (IOException e) {
            return ResponseEntity.status(500).body("Could not upload the file: " + fileName); // 返回错误消息
        }
    }

    @GetMapping("v2/fpvs")
    public List<FPVEditDto> getV2FPVs(@RequestParam String token) {
        if(token == null || token.equals("")) {
            throw new RuntimeException("token not null!");
        }
        jwtUtil.extractUsername(token);
        return service.getFPVs();
    }

}
