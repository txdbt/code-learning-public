package com.example.deptuser.controller;

import com.example.deptuser.entity.Department;
import com.example.deptuser.repository.DepartmentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * 页面控制器：把“部门 + 部门下的用户”一次性查出来交给 Thymeleaf 渲染
 */
@Controller
public class DeptUserController {

    private final DepartmentRepository departmentRepository;

    public DeptUserController(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @GetMapping({"/", "/dept-user"})
    public String deptUserPage(Model model) {
        List<Department> departments = departmentRepository.findAllByOrderByDeptIdAsc();

        // 触发一对多集合的加载（模板中遍历时也可正常懒加载，这里提前统计总人数）
        long totalUsers = departments.stream()
                .mapToLong(d -> d.getUsers().size())
                .sum();

        model.addAttribute("departments", departments);
        model.addAttribute("deptCount", departments.size());
        model.addAttribute("userCount", totalUsers);
        return "dept-user";
    }
}
