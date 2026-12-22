package com.example.ems.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class IncreaseSalaryDTO {
    @NotNull(message = "调薪金额不能为空")
    @Positive(message = "调薪金额必须大于0")
    private BigDecimal amount;

    public IncreaseSalaryDTO() {
    }

    public BigDecimal getAmount() {
        return amount;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
