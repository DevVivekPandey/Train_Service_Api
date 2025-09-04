package com.trains.trains.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.trains.trains.api.model.StationShedule;
import com.trains.trains.api.model.StationUpdateDTO;
import com.trains.trains.api.service.StationSerivice;

@RestController
@RequestMapping("/stations")
public class StationController {

    @Autowired
    private StationSerivice stationService;
    @GetMapping
    public ResponseEntity<List<String>> getAllStations() {
        return ResponseEntity.ok(stationService.getAllStations());
    }

    @GetMapping("/{stationName}")
    public ResponseEntity<List<StationShedule>> getStationSchedule(@PathVariable String stationName) {
        return ResponseEntity.ok(stationService.getStationSchedule(stationName));
    }

    @PostMapping("/{stationName}")
    public ResponseEntity<String> addOrUpdateStation(
            @PathVariable String stationName,
            @RequestBody StationUpdateDTO dto) {

        stationService.addOrUpdateStation(stationName, dto);
        return ResponseEntity.ok("Station schedule updated successfully");
    }
}
