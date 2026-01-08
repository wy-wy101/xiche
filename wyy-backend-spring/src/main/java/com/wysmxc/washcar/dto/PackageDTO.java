package com.wysmxc.washcar.dto;

import com.wysmxc.washcar.entity.Package;
import java.math.BigDecimal;

public class PackageDTO {

    private Long id;
    private String name;
    private Integer duration;
    private BigDecimal price;
    private String description;

    public PackageDTO() {}

    public PackageDTO(Package pkg) {
        this.id = pkg.getId();
        this.name = pkg.getName();
        this.duration = pkg.getDuration();
        this.price = pkg.getPrice();
        this.description = pkg.getDescription();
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

