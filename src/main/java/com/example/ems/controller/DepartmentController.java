package com.example.ems.controller;

import com.example.ems.dto.DepartmentDTO;
import com.example.ems.dto.UpdateDepartmentDTO;
import com.example.ems.entity.Department;
import com.example.ems.service.DepartmentService;
import com.example.ems.common.Result;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DepartmentController {
    private final DepartmentService departmentService;
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("/departments")
    public Result<List<Department>> getAllDepartments() {
        return Result.success(departmentService.getAllDepartments());
    }

    @PostMapping("/departments")
    public Result<Boolean> addDepartment(
            @RequestBody @Valid DepartmentDTO departmentDTO) {
        return Result.success(departmentService.addDepartment(departmentDTO));
    }

    @PutMapping("/departments/{id}")
    public Result<Boolean> updateDepartment(
            @PathVariable Integer id,
            @RequestBody @Valid UpdateDepartmentDTO dto) {
        return Result.success(departmentService.updateDepartment(id, dto));
    }

    @DeleteMapping("/departments/{id}")
    public Result<Boolean> deleteDepartment(@PathVariable Integer id) {
        return Result.success(departmentService.deleteDepartment(id));
    }
}
