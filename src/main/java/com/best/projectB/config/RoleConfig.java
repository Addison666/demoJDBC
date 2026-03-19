package com.best.projectB.config;


import com.best.projectB.dao.UserRoleRepository;
import com.best.projectB.entity.UserRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Configuration
public class RoleConfig {

    @Autowired
    private UserRoleRepository userRoleRepository;


    @Bean
    public Map<String,String> mapRole() {
        List<UserRole> userRole = userRoleRepository.findAll();
        return userRole.stream().collect(Collectors.toMap(UserRole::getRole, UserRole::getPath));

    }
}
