package com.example.demo.repository;

import com.example.demo.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ShowRepository extends JpaRepository<Show, Long> {

    Page<Show> findByCity(String city, Pageable pageable);
}