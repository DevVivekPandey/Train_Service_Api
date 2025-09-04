package com.trains.trains.api.model;

import lombok.Data;

import java.util.List;

@Data
public class TrainShedule {
private String arrrival;
private  String departure;
private  String  day;
private List<String> days;

}
