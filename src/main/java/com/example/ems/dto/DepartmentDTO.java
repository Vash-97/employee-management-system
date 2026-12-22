package com.example.ems.dto;

import jakarta.validation.constraints.NotBlank;

public class DepartmentDTO {
    @NotBlank(message = "部门名称不能为空")
    private String name;

    public DepartmentDTO() {}

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
