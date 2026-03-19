package com.best.projectB.service;


import com.best.projectB.config.RoleConfig;
import com.best.projectB.dao.UserRoleRepository;
import com.best.projectB.entity.UserRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {


    @Autowired
    private UserRoleRepository roleRepository;

    @Autowired
    private RoleConfig roleConfig;

    public void createRole(UserRole userRole){
        roleRepository.save(userRole);
    }

    public void updateRole(UserRole userRole) {
       UserRole role =  roleRepository.findById(userRole.getId()).get();
       if(role != null) {
           role.setRole(userRole.getRole());
       }
       role = userRole;
        roleRepository.save(role);
        roleConfig.mapRole().put(role.getRole(), role.getPath());
    }

    public List<UserRole> getRoles() {
        return roleRepository.findAll();
    }

    public void deleteById(Long id) {
        roleRepository.deleteById(id);
    }
}
