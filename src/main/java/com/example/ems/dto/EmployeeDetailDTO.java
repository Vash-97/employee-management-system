package com.example.ems.dto;

import java.math.BigDecimal;

public class EmployeeDetailDTO {
    private Integer id;
    private String name;
    private BigDecimal salary;
    private String departmentName;

    public EmployeeDetailDTO() {
    }
    public EmployeeDetailDTO(Integer id, String name, BigDecimal salary, String departmentName) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.departmentName = departmentName;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public BigDecimal getSalary() {
        return salary;
    }
    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }
    public String getDepartmentName() {
        return departmentName;
    }
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}
