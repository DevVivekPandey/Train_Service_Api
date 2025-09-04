package com.trains.trains.api.model;

import java.util.List;

import lombok.Data;

@Data
public class StationShedule {
    private String trainId;
    private String arrival;
    private String departure;
    private String day;          
    private List<String> days;   
}
