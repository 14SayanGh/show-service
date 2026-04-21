package com.example.demo.service;

import com.example.demo.dto.ShowResponseDTO;
import com.example.demo.entity.Show;
import com.example.demo.repository.ShowRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class ShowService {

    @Autowired
    private ShowRepository repo;

    public Page<ShowResponseDTO> getShows(String city, int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

        return repo.findByCity(city, pageable)
                .map(show -> new ShowResponseDTO(
                        show.getId(),
                        show.getMovie(),
                        show.getCity(),
                        show.getStartTime(),
                        show.getPrice()
                ));
    }
}