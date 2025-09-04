package com.trains.trains.api.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trains.trains.api.model.StationShedule;
import com.trains.trains.api.model.StationUpdateDTO;

@Service
public class StationSerivice {

    @Autowired
    private TrainService trainService;

    public List<String> getAllStations() {
        Set<String> stations = new HashSet<>();
        for (String trainId : trainService.getAllTrainsId()) {
            Map<String, Object> schedule = trainService.getSheduleForTrain(trainId);
            if (schedule != null) {
                stations.addAll(schedule.keySet());
            }
        }
        return new ArrayList<>(stations);
    }

   
    public List<StationShedule> getStationSchedule(String stationName) {
        List<StationShedule> result = new ArrayList<>();

        for (String trainId : trainService.getAllTrainsId()) {
            Map<String, Object> schedule = trainService.getSheduleForTrain(trainId);
            if (schedule != null && schedule.containsKey(stationName)) {
                Map<String, Object> stopData = (Map<String, Object>) schedule.get(stationName);

                StationShedule dto = new StationShedule();
                dto.setTrainId(trainId);
                dto.setArrival((String) stopData.get("arrival"));
                dto.setDeparture((String) stopData.get("departure"));
                dto.setDay((String) stopData.get("day"));
                dto.setDays((List<String>) stopData.get("days"));

                result.add(dto);
            }
        }
        return result;
    }

    public void addOrUpdateStation(String stationName, StationUpdateDTO dto) {
        Map<String, Object> trainSchedule = trainService.getSheduleForTrain(dto.getTrainId());

        if (trainSchedule == null) {
            trainSchedule = new LinkedHashMap<>();
        }

        Map<String, Object> stopData = new HashMap<>();
        stopData.put("arrival", dto.getArrival());
        stopData.put("departure", dto.getDeparture());
        stopData.put("days", dto.getDays());

        trainSchedule.put(stationName, stopData);
    }
}

