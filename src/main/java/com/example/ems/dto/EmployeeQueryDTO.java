package com.example.ems.dto;

import java.math.BigDecimal;
public class EmployeeQueryDTO {
    private String name;
    private BigDecimal minSalary;
    private BigDecimal maxSalary;
    private Integer departmentId;

    public EmployeeQueryDTO() {
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

    public BigDecimal getMinSalary() {
        return minSalary;
    }
    public void setMinSalary(BigDecimal minSalary) {
        this.minSalary = minSalary;
    }
    public BigDecimal getMaxSalary() {
        return maxSalary;
    }
    public void setMaxSalary(BigDecimal maxSalary) {
        this.maxSalary = maxSalary;
    }
    public Integer getDepartmentId() {
        return departmentId;
    }
    public void setDepartmentId(Integer departmentId) {
        this.departmentId = departmentId;
    }
}
