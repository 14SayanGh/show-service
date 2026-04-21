package com.example.demo.dto;

import jakarta.validation.constraints.*;

public class ShowRequestDTO {

    @NotBlank(message = "City is required")
    private String city;

    @Min(value = 0, message = "Page must be >= 0")
    private int page = 0;

    @Min(value = 1, message = "Size must be >= 1")
    @Max(value = 50, message = "Size must be <= 50")
    private int size = 5;

    private String sortBy = "startTime";

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public int getPage() { return page; }
    public void setPage(int page) { this.page = page; }

    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }

    public String getSortBy() { return sortBy; }
    public void setSortBy(String sortBy) { this.sortBy = sortBy; }
}
