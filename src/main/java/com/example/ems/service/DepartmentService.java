package com.example.ems.service;

import com.example.ems.dto.DepartmentDTO;
import com.example.ems.dto.UpdateDepartmentDTO;
import com.example.ems.dto.UpdateEmployeeDepartmentDTO;
import com.example.ems.entity.Department;
import com.example.ems.exception.BusinessException;
import com.example.ems.mapper.DepartmentMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentMapper departmentMapper;
    public DepartmentService(DepartmentMapper departmentMapper) {
        this.departmentMapper = departmentMapper;
    }
    public List<Department> getAllDepartments() {
        return departmentMapper.findAllDepartments();
    }

    public boolean addDepartment(DepartmentDTO departmentDTO) {
        Department department = new Department();
        department.setName(departmentDTO.getName());
        return departmentMapper.insert(department) > 0;
    }

    public boolean updateDepartment(Integer id, UpdateDepartmentDTO dto) {
        Department department = new Department();
        department.setId(id);
        department.setName(dto.getName());
        int rows = departmentMapper.update(department);

        if (rows == 0) {
            throw new BusinessException("部门不存在");
        }

        return true;
    }

    public boolean deleteDepartment(Integer id) {
        int rows = departmentMapper.delete(id);
        if (rows == 0) {
            throw new BusinessException("部门不存在");
        }
        return true;
    }


}
