package com.example.deptuser.repository;

import com.example.deptuser.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {

    /** 按部门ID升序查询所有部门 */
    List<Department> findAllByOrderByDeptIdAsc();
}
