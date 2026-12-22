package com.example.ems.dto;

import jakarta.validation.constraints.NotBlank;

public class UpdateDepartmentDTO {
    @NotBlank(message = "部门名称不能为空")
    private String name;
    public UpdateDepartmentDTO(){}
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
