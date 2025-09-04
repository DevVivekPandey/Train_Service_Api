package com.trains.trains.api;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.trains.trains.api.service.SearchService;
import com.trains.trains.api.service.StationSerivice;
import com.trains.trains.api.service.TrainService;

@SpringBootTest
class ApplicationTests {

    @Autowired
    private TrainService trainService;

    @Autowired
    private SearchService searchService;

    @Autowired
    private StationSerivice stationService;

    @Test
    void contextLoads() {
    }

   
    @Test
    void testTrainServiceLoadsData() {
        assertThat(trainService).isNotNull();
        assertThat(trainService.getAllTrainsId()).isNotEmpty();
    }

   
    @Test
    void testStationServiceReturnsStations() {
        assertThat(stationService).isNotNull();
        assertThat(stationService.getAllStations()).isNotEmpty();
    }

    
    @Test
    void testSearchServiceFindsTrains() {
        assertThat(searchService).isNotNull();

        var results = searchService.findTrainsBetweenStations("Delhi", "Mumbai");
        assertThat(results).isNotNull();
    }
}
