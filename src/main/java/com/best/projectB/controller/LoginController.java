package com.best.projectB.controller;

import com.best.projectB.dto.User;
import com.best.projectB.dto.UserDto;
import com.best.projectB.dto.UserInfo;
import com.best.projectB.dto.UserInfoDto;
import com.best.projectB.service.UserInfoService;
import com.best.projectB.utils.JwtUtil;
import com.best.projectB.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@RestController
public class LoginController {

    @Autowired
    private UserInfoService userInfoService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("login")
    public Map<String, String> login(@RequestBody User user) {

        if (user.getUsername().equals("123") && user.getPassword().equals("123")) {
            return Map.of("token", "success");
        }
        return Map.of("token", "error");
    }

    @GetMapping("user/info")
    public UserInfo getInfo(@RequestParam Long id) {

        if (id==1L) {
            UserInfo userInfo = new UserInfo();
            userInfo.setId(1L);
            userInfo.setAge(18);
            userInfo.setName("James");
            userInfo.setNickName("kuli");
            userInfo.setAddress("马家堡子第二生产队！");
            return userInfo;
        } else
            return new UserInfo();
    }


    @PostMapping("v1/login")
    public Result<UserDto> login(@RequestBody UserInfoDto dto) {
        UserDto userDto = userInfoService.login(dto.getUsername(), dto.getPassword());
        return new Result<>(userDto, Result.SUCCESS);
    }

    @PostMapping("v2/login")
    public Result<String> loginV2(@RequestBody UserInfoDto dto) {
        String token = userInfoService.loginV2(dto.getUsername(), dto.getPassword());
        return new Result<>(token, Result.SUCCESS);
    }

    @GetMapping("token")
    public String generateToken(@RequestParam String userName, String userId){
        return jwtUtil.generateToken(userName,userId);
    }

    @GetMapping("deToken")
    public Map<String, String> token(@RequestParam String token){
        return jwtUtil.getInfo(token);
    }
    @PostMapping("v2/logout")
    public Result<String> logout() {
        return new Result<>("登出成功", Result.SUCCESS);
    }

}
