package com.example.ems.service;

import com.example.ems.dto.*;
import com.example.ems.entity.Department;
import com.example.ems.exception.BusinessException;
import com.example.ems.common.PageResult;
import com.example.ems.entity.Employee;
import com.example.ems.mapper.DepartmentMapper;
import com.example.ems.mapper.EmployeeMapper;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.math.BigDecimal;

@Service
public class EmployeeService {
    private static final Logger log = LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeMapper employeeMapper;
    private final DepartmentMapper departmentMapper;
    public EmployeeService(EmployeeMapper employeeMapper, DepartmentMapper departmentMapper) {
        this.employeeMapper = employeeMapper;
        this.departmentMapper = departmentMapper;
    }

    public String getEmployeeName(Integer id) {
        return employeeMapper.findNameById(id);
    }

    public Employee getEmployeeById(Integer id) {
        log.debug("开始查询员工，员工ID：{}", id);
        Employee employee = employeeMapper.findById(id);
        if (employee == null) {
            log.warn("员工不存在，员工ID：{}", id);
            throw new BusinessException("员工不存在");
        }
        log.info("查询员工成功，员工ID：{}", id);
        return employee;
    }

    public boolean addEmployee(EmployeeDTO employeeDTO) {
        Employee employee = new Employee();
        employee.setName(employeeDTO.getName());
        employee.setSalary(employeeDTO.getSalary());
        return employeeMapper.insert(employee) > 0;
    }

    public boolean updateEmployee(Integer id, UpdateEmployeeDTO updateEmployeeDTO) {
        if (updateEmployeeDTO.getName() == null && updateEmployeeDTO.getSalary() == null) {
            return false;
        }
        Employee employee = new Employee();
        employee.setId(id);
        employee.setName(updateEmployeeDTO.getName());
        employee.setSalary(updateEmployeeDTO.getSalary());
        return employeeMapper.update(employee) > 0;
    }

    public boolean deleteEmployee(Integer id) {
        return employeeMapper.delete(id) > 0;
    }

    public List<Employee> getAllEmployees() {
        return employeeMapper.findAll(100, 0);
    }

    public PageResult<Employee> getEmployeesByPage(int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        Long total = employeeMapper.countEmployees();
        Long totalPages = (total + pageSize - 1) / pageSize;
        List<Employee> records = employeeMapper.findAll(pageSize, offset);
        return new PageResult<Employee>(total, page, pageSize, totalPages, records);
    }

    public int increaseAllSalary(BigDecimal amount) {
        return employeeMapper.increaseAllSalary(amount);
    }

    public PageResult<Employee> searchEmployees(EmployeeQueryDTO queryDTO,int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        long total = employeeMapper.countSearchEmployees(queryDTO);
        List<Employee> records = employeeMapper.searchEmployees(queryDTO, pageSize, offset);
        long totalPages = (total + pageSize - 1) / pageSize;
        return new PageResult<Employee>(total, page, pageSize, totalPages, records);
    }

    public List<EmployeeDetailDTO> getAllEmployeeDetails() {
        return employeeMapper.findAllEmployeeDetails();
    }

    public boolean updateEmployeeDepartment(
            Integer employeeId,
            UpdateEmployeeDepartmentDTO dto
    ) {
        Employee employee = employeeMapper.findById(employeeId);
        if (employee == null) {
            throw new BusinessException("员工不存在");
        }
        Department department = departmentMapper.findById(dto.getDepartmentId());
        if (department == null) {
            throw new BusinessException("部门不存在");
        }
        return employeeMapper.updateDepartment(employeeId,dto.getDepartmentId()) > 0;
    }

    public PageResult<EmployeeDetailDTO> searchEmployeeDetails(
            EmployeeQueryDTO queryDTO,
            int page,
            int pageSize
    ) {
        int offset = (page - 1) * pageSize;
        long total = employeeMapper.countSearchEmployees(queryDTO);
        List<EmployeeDetailDTO> records = employeeMapper.searchEmployeeDetails(queryDTO, pageSize, offset);
        long totalPages = (total + pageSize - 1) / pageSize;
        return new PageResult<>(total, page, pageSize, totalPages, records);
    }
}