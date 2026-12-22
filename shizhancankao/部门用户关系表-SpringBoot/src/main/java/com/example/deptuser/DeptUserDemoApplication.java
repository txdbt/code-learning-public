package com.example.deptuser;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 部门-用户关系表 实验程序入口
 * 技术栈：Spring Boot + Spring Data JPA + Thymeleaf + H2（内存数据库）
 */
@SpringBootApplication
public class DeptUserDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DeptUserDemoApplication.class, args);
    }
}
