package com.example.ems.controller;

import com.example.ems.dto.*;
import com.example.ems.common.PageResult;
import com.example.ems.common.Result;
import com.example.ems.entity.Employee;
import com.example.ems.service.EmployeeService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.util.List;

@Validated
@RestController
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employees/{id}/name")
    public String getEmployeeName(@PathVariable Integer id) {
        return employeeService.getEmployeeName(id);
    }
    @GetMapping("/employees/{id}")
    public Result<Employee> getEmployeeById(@PathVariable Integer id) {
        return Result.success(employeeService.getEmployeeById(id));
    }

    @PostMapping("/employees")
    public Result<Boolean> addEmployee(@RequestBody @Valid EmployeeDTO employeeDTO) {
        return Result.success(employeeService.addEmployee(employeeDTO));
    }
    @PutMapping("/employees/{id}")
    public Result<Boolean> updateEmployee(
            @PathVariable Integer id,
            @RequestBody @Valid UpdateEmployeeDTO updateEmployeeDTO) {

        return Result.success(
                employeeService.updateEmployee(id, updateEmployeeDTO)
        );
    }

    @DeleteMapping("/employees/{id}")
    public Result<Boolean> deleteEmployee(@PathVariable Integer id) {
        return Result.success(employeeService.deleteEmployee(id));
    }

    @GetMapping("/employees")
    public Result<List<Employee>> getAllEmployees() {
        return Result.success(employeeService.getAllEmployees());
    }
    @GetMapping("/employees/page")
    public Result<PageResult<Employee>> getEmployeesByPage(
            @RequestParam(defaultValue = "1")
            @Min(value = 1, message = "页码必须大于等于1")
            int page,
            @RequestParam(defaultValue = "10")
            @Min(value = 1, message = "页大小必须大于等于1")
            @Max(value = 100, message = "每页最多查询100条")
            int pageSize
    ) {
        return Result.success(employeeService.getEmployeesByPage(page, pageSize));
    }

    @PutMapping("/employees/salary/increase")
    public Result<Integer> increaseAllSalary(@RequestBody @Valid IncreaseSalaryDTO increaseSalaryDTO) {
        return Result.success(employeeService.increaseAllSalary(increaseSalaryDTO.getAmount()));
    }

    @GetMapping("/employees/search")
    public Result<PageResult<Employee>> searchEmployees(
            EmployeeQueryDTO queryDTO,
            @RequestParam(defaultValue = "1")
            @Min(value = 1, message = "页码必须大于等于1")
            int page,
            @RequestParam(defaultValue = "10")
            @Min(value = 1, message = "页大小必须大于等于1")
            @Max(value = 100, message = "每页最多查询100条")
            int pageSize
    ) {
        return Result.success(employeeService.searchEmployees(queryDTO, page, pageSize));
    }

    @GetMapping("/employees/details")
    public Result<List<EmployeeDetailDTO>> getAllEmployeeDetails() {
        return Result.success(employeeService.getAllEmployeeDetails());
    }

    @PutMapping("/employees/{id}/department")
    public Result<Boolean> updateEmployeeDepartment(
            @PathVariable Integer id,
            @RequestBody @Valid UpdateEmployeeDepartmentDTO updateEmployeeDepartmentDTO
    ) {
        return Result.success(employeeService.updateEmployeeDepartment(id, updateEmployeeDepartmentDTO));
    }

    @GetMapping("/employees/search/details")
    public Result<PageResult<EmployeeDetailDTO>> searchEmployeeDetails(
            EmployeeQueryDTO queryDTO,
            @RequestParam(defaultValue = "1")
            @Min(value = 1, message = "页码必须大于等于1")
            int page,
            @RequestParam(defaultValue = "10")
            @Min(value = 1, message = "页大小必须大于等于1")
            @Max(value = 100, message = "每页最多查询100条")
            int pageSize
    ) {
        return Result.success(employeeService.searchEmployeeDetails(queryDTO, page, pageSize));
    }
}