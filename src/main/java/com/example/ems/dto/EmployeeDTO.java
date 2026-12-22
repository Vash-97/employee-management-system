package com.example.ems.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public class EmployeeDTO {
    @NotBlank(message = "员工姓名不能为空")
    private String name;
    @NotNull(message = "员工工资不能为空")
    @PositiveOrZero(message = "员工工资不能为负数")
    private BigDecimal salary;

    public EmployeeDTO() {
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
}
