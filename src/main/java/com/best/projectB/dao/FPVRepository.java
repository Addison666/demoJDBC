package com.best.projectB.dao;

import com.best.projectB.entity.FPV;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface FPVRepository extends JpaRepository<FPV, Long>, JpaSpecificationExecutor<FPV> {

    @Query(value = "select * from fpv_01 where existed = 0", nativeQuery = true)
    public List<FPV> selectAll();

    @Query(value = "select * from fpv_01 where existed = 0 and id = ?", nativeQuery = true)
    public FPV selectExistedById(Long id);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = "update fpv_01  SET name = ?1 where id = ?2 ", nativeQuery = true)
    public int updateNameById(String name, Long id);


}
