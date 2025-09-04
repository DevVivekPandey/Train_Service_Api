package com.trains.trains.api.model;

import java.util.List;

import lombok.Data;


@Data
public class StationUpdateDTO {
    private String trainId;
    private String arrival;
    private String departure;
    private List<String> days;   
}
