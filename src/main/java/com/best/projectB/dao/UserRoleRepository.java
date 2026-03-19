package com.best.projectB.dao;

import com.best.projectB.entity.UserInfo;
import com.best.projectB.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRoleRepository  extends JpaRepository<UserRole, Long>, JpaSpecificationExecutor<UserRole> {


    @Query(value = "select * from user_role where user_id = ?", nativeQuery = true)
    UserRole getRoleByUserID(Long userId);
}
