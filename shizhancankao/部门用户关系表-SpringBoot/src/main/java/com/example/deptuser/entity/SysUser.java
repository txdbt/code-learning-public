package com.example.deptuser.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * 用户表：多个用户属于一个部门（多对一）
 * 注意：表名使用 sys_user，避免与数据库关键字 user 冲突
 */
@Entity
@Table(name = "sys_user")
public class SysUser {

    /** 自增主键（技术主键，页面不展示） */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 页面展示的用户ID，与实验数据保持一致 */
    @Column(name = "user_id", nullable = false)
    private Integer userId;

    /** 姓名 */
    @Column(name = "user_name", nullable = false, length = 50)
    private String userName;

    /** 性别 */
    @Column(name = "gender", length = 4)
    private String gender;

    /** 邮箱 */
    @Column(name = "email", length = 100)
    private String email;

    /** 所属部门 */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dept_id")
    private Department department;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
