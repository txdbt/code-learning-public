package com.example.deptuser.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * 部门表：一个部门下有多个用户（一对多）
 */
@Entity
@Table(name = "dept")
public class Department {

    /** 部门ID，实验中直接指定 1、2、3 */
    @Id
    @Column(name = "dept_id")
    private Integer deptId;

    /** 部门名称 */
    @Column(name = "dept_name", nullable = false, length = 50)
    private String deptName;

    /** 部门地址 */
    @Column(name = "dept_address", length = 100)
    private String deptAddress;

    /** 该部门下的用户列表 */
    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    @OrderBy("id ASC")
    private List<SysUser> users = new ArrayList<>();

    public Integer getDeptId() {
        return deptId;
    }

    public void setDeptId(Integer deptId) {
        this.deptId = deptId;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getDeptAddress() {
        return deptAddress;
    }

    public void setDeptAddress(String deptAddress) {
        this.deptAddress = deptAddress;
    }

    public List<SysUser> getUsers() {
        return users;
    }

    public void setUsers(List<SysUser> users) {
        this.users = users;
    }
}
