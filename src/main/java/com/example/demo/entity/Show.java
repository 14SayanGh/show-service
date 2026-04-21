package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity

public class Show {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String movie;
    private String city;
    private LocalDateTime startTime;
    private Double price;

    // Getters & Setters
    public Long getId() { return id; }

    public String getMovie() { return movie; }
    public void setMovie(String movie) { this.movie = movie; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}