package com.example.deptuser.config;

import com.example.deptuser.entity.Department;
import com.example.deptuser.entity.SysUser;
import com.example.deptuser.repository.DepartmentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 启动时写入实验数据（H2 内存库，重启即重建）
 * 数据与实验要求中的“部门-用户关系表”截图保持一致
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final DepartmentRepository departmentRepository;

    public DataInitializer(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public void run(String... args) {
        if (departmentRepository.count() > 0) {
            return;
        }

        saveDepartment(1, "亚太研发部1", "黄埔工业园区12栋1905",
                List.of(
                        new Object[]{30, "test034", "男", "test02@123.com"},
                        new Object[]{29, "test01", "男", "test01@123.com"},
                        new Object[]{23, "赵六", "男", "zhangsan@123.com"}
                ));

        saveDepartment(2, "亚太研发部2", "黄埔工业园区12栋1005室",
                List.of(
                        new Object[]{26, "admin", "男", ""},
                        new Object[]{27, "张三", "男", "zhangsan@123.com"},
                        new Object[]{24, "丁琪", "女", "zhangsan@123.com"}
                ));

        saveDepartment(3, "市场部", "中银大厦",
                List.of(
                        new Object[]{26, "李四", "男", "zhangsan@123.com"},
                        new Object[]{25, "王五", "男", "zhangsan@123.com"}
                ));
    }

    private void saveDepartment(int deptId, String deptName, String deptAddress, List<Object[]> rows) {
        Department dept = new Department();
        dept.setDeptId(deptId);
        dept.setDeptName(deptName);
        dept.setDeptAddress(deptAddress);

        for (Object[] row : rows) {
            SysUser user = new SysUser();
            user.setUserId((Integer) row[0]);
            user.setUserName((String) row[1]);
            user.setGender((String) row[2]);
            user.setEmail((String) row[3]);
            user.setDepartment(dept);
            dept.getUsers().add(user);
        }

        departmentRepository.save(dept);
    }
}
