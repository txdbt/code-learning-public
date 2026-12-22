package com.example.deptuser.repository;

import com.example.deptuser.entity.SysUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SysUserRepository extends JpaRepository<SysUser, Long> {

    /** 按部门ID查询用户，可选的使用示例 */
    List<SysUser> findByDepartmentDeptIdOrderByIdAsc(Integer deptId);
}
