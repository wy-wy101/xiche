package com.wysmxc.washcar.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

@Entity
@Table(name = "packages")
public class Package {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "套餐名称不能为空")
    @Column(nullable = false, length = 50)
    private String name;

    @NotNull(message = "服务时长不能为空")
    @Positive(message = "服务时长必须大于0")
    @Column(nullable = false)
    private Integer duration; // 服务时长（分钟）

    @NotNull(message = "套餐价格不能为空")
    @Positive(message = "套餐价格必须大于0")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price; // 套餐价格

    @Column(columnDefinition = "TEXT")
    private String description; // 套餐描述

    // Constructors
    public Package() {}

    public Package(String name, Integer duration, BigDecimal price, String description) {
        this.name = name;
        this.duration = duration;
        this.price = price;
        this.description = description;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

