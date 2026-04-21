package com.sayan.show.controller;

import com.sayan.show.dto.ShowRequestDTO;
import com.sayan.show.dto.ShowResponseDTO;
import com.sayan.show.service.ShowService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/shows")
public class ShowController {

    @Autowired
    private ShowService service;

    @PostMapping("/search")
    public Page<ShowResponseDTO> getShows(@Valid @RequestBody ShowRequestDTO request) {
        return service.getShows(
                request.getCity(),
                request.getPage(),
                request.getSize(),
                request.getSortBy()
        );
    }
}
