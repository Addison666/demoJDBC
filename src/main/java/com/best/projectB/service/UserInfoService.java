package com.best.projectB.service;


import com.best.projectB.dao.UserInfoRepository;
import com.best.projectB.dao.UserRoleRepository;
import com.best.projectB.dto.UserDto;
import com.best.projectB.entity.UserInfo;
import com.best.projectB.entity.UserRole;
import com.best.projectB.exception.UserNotFoundException;
import com.best.projectB.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserInfoService {



    @Autowired
    JwtUtil jwtUtil;
    @Autowired
    private UserInfoRepository userInfoRepository;

    @Autowired
    private UserRoleRepository roleRepository;

    public UserDto login(String username, String password) {

        UserInfo info = userInfoRepository.getUserByName(username);
        if(info == null) {
            throw new UserNotFoundException("用户不存在!");
        }

        if(!info.getPassword().equals(password)){
            throw new UserNotFoundException("密码错误");
        }
        UserDto dto = new UserDto();

        dto.setId(info.getId());
        dto.setUsername(info.getUsername());
        return dto;
    }

    public String loginV2(String username, String password) {

        UserInfo info = userInfoRepository.getUserByName(username);
        if(info == null) {
            throw new UserNotFoundException("用户不存在!");
        }

        if(!info.getPassword().equals(password)){
            throw new UserNotFoundException("密码错误");
        }

        UserRole role = roleRepository.getRoleByUserID(info.getId());

        String r = role.getRole();

        String token = jwtUtil.generateToken(info.getUsername(),String.valueOf(info.getId()), r);
        return token;
    }

}
