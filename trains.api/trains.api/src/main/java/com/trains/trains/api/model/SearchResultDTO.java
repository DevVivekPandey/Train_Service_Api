package com.trains.trains.api.model;

import java.util.List;

import lombok.Data;

@Data
public class SearchResultDTO {
    private String trainId;
    private String fromStation;
    private String toStation;
    private String departureTime;
    private String arrivalTime;
    private List<String> days;   
}
