package com.trains.trains.api.service;

import com.trains.trains.api.model.TrainRequestDTO;
import com.trains.trains.api.utility.JsonReaderUtil;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Service
public class TrainService {

    private static   Map<String, Map<String,Object>> trainData = new HashMap<>();

    @Autowired
    private JsonReaderUtil jsonReader;

    @PostConstruct
    public void init ()  throws IOException

    {

        trainData= jsonReader.readJson("trains.json");
    }
    public List<String> getAllTrainsId() {

        return  new ArrayList<>(trainData.keySet());
    }


    public List<Map <String, Object>> getAllTrainsBrief ()
    {
        List<Map<String,Object>> result =  new ArrayList<>();
        for (Map.Entry<String,Map<String,Object>> entry  : trainData.entrySet())
        {
            String  trainId = entry.getKey();
            Map<String ,Object> sheduleMap = entry.getValue();
            List<String> stations = new ArrayList<>(sheduleMap.keySet());
            String startStation = stations.get(0);
            String endStation = stations.get(stations.size() -1);

            Map<String, Object> start = (Map<String, Object>)sheduleMap.get(startStation);
            Map<String, Object> end = (Map<String, Object>)sheduleMap.get(endStation);
            Map<String,Object> trainInfo = new HashMap<>();

            trainInfo.put("tainId",trainId);
            trainInfo.put("route",stations);
            trainInfo.put("startTime",start.get("arrival"));
            trainInfo.put("endTime",start.get("arrival"));

            result.add(trainInfo);

        }
        return  result;
    }


    public Map<String, Object> getSheduleForTrain(String trainId) {
        return  trainData.get(trainId);
    }

    public void addTrain(TrainRequestDTO dto) {
        trainData.put(dto.getTrainId(),  new HashMap<>(dto.getSchedule()));
    }
}
