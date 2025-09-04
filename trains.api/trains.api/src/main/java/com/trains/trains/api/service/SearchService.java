package com.trains.trains.api.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trains.trains.api.model.SearchResultDTO;

@Service
public class SearchService {

    @Autowired
    private TrainService trainService;

  /**
 * 
 * @param fromStation starting station
 * @param toStation   destination station
 * @return list of SearchResultDTO
 */

    public List<SearchResultDTO> findTrainsBetweenStations(String fromStation, String toStation) {
        List<SearchResultDTO> results = new ArrayList<>();


        for (String trainId : trainService.getAllTrainsId()) {
            Map<String, Object> schedule = trainService.getSheduleForTrain(trainId);
            if (schedule == null) continue;

            List<String> stations = new ArrayList<>(schedule.keySet());

            int fromIndex = stations.indexOf(fromStation);
            int toIndex = stations.indexOf(toStation);

            
            if (fromIndex != -1 && toIndex != -1 && fromIndex < toIndex) {
                Map<String, Object> fromData = (Map<String, Object>) schedule.get(fromStation);
                Map<String, Object> toData = (Map<String, Object>) schedule.get(toStation);

                SearchResultDTO dto = new SearchResultDTO();
                dto.setTrainId(trainId);
                dto.setFromStation(fromStation);
                dto.setToStation(toStation);
                dto.setDepartureTime((String) fromData.get("departure"));
                dto.setArrivalTime((String) toData.get("arrival"));
                dto.setDays((List<String>) fromData.get("days")); 

                results.add(dto);
            }
        }

        return results;
    }
}
