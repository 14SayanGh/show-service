package com.example.demo.dto;

import java.time.LocalDateTime;

public class ShowResponseDTO {

    private Long id;
    private String movie;
    private String city;
    private LocalDateTime startTime;
    private Double price;

    public ShowResponseDTO(Long id, String movie, String city, LocalDateTime startTime, Double price) {
        this.id = id;
        this.movie = movie;
        this.city = city;
        this.startTime = startTime;
        this.price = price;
    }

    public Long getId() { return id; }
    public String getMovie() { return movie; }
    public String getCity() { return city; }
    public LocalDateTime getStartTime() { return startTime; }
    public Double getPrice() { return price; }
}