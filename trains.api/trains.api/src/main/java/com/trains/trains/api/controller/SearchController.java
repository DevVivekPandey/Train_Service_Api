package com.trains.trains.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.trains.trains.api.model.SearchResultDTO;
import com.trains.trains.api.service.SearchService;

@RestController
@RequestMapping("/search")
public class SearchController {

    @Autowired
    private SearchService searchService;

   
    @GetMapping
    public ResponseEntity<List<SearchResultDTO>> searchTrains(
            @RequestParam("from") String fromStation,
            @RequestParam("to") String toStation) {

        List<SearchResultDTO> results = searchService.findTrainsBetweenStations(fromStation, toStation);
        return ResponseEntity.ok(results);
    }
}

