package com.example.ems.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class UpdateEmployeeDepartmentDTO {
    @NotNull(message = "部门 ID 不能为空")
    @Positive(message = "部门 ID 必须大于 0")
    private Integer departmentId;

    public UpdateEmployeeDepartmentDTO(){}

    public Integer getDepartmentId() {
        return departmentId;
    }
    public void setDepartmentId(Integer departmentId) {
        this.departmentId = departmentId;
    }
}
