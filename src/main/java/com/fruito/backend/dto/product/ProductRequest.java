package com.fruito.backend.dto.product;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductRequest {

    @NotBlank
    private String name;

    @NotNull
    @Min(1)
    private Integer price;

    @NotBlank
    private String description;

    // getters & setters
    public String getName() { return name; }
    public Integer getPrice() { return price; }
    public String getDescription() { return description; }

    public void setName(String name) { this.name = name; }
    public void setPrice(Integer price) { this.price = price; }
    public void setDescription(String description) { this.description = description; }
}
