package com.example.ems.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;

public class UpdateEmployeeDTO {
    @Pattern(regexp = ".*\\S.*", message = "员工姓名不能为空或全为空格")
    private String name;

    @PositiveOrZero(message = "员工工资不能为负数")
    private BigDecimal salary;

    public UpdateEmployeeDTO(){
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
