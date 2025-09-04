package com.trains.trains.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Map;

@Data
public class TrainRequestDTO {
    @JsonProperty("train_id")
    private  String trainId;
    private Map<String,TrainShedule> schedule;
}
