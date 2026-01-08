package com.wysmxc.washcar.dto;

import jakarta.validation.constraints.NotBlank;

public class OrderStatusDTO {

    @NotBlank(message = "状态不能为空")
    private String status; // "已预约" 或 "已完成"

    // Getters and Setters
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}







