package com.trains.trains.api.controller;

import com.trains.trains.api.model.TrainRequestDTO;
import com.trains.trains.api.service.TrainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/trains")
public class TrainController {

    @Autowired
    private TrainService trainService;

    @GetMapping
    public ResponseEntity<List<Map<String,Object>>> getAllTrains ()
    {
        return  ResponseEntity.ok(trainService.getAllTrainsBrief());
    }

    @GetMapping ("/{trainId}")
    public ResponseEntity <Map<String,Object>> getTrainShedule (@PathVariable String trainId)
    {
        return  ResponseEntity.ok(trainService.getSheduleForTrain(trainId));
    }

    @PostMapping
    public  ResponseEntity<String> addTrain (@RequestBody TrainRequestDTO dto)
    {
        trainService.addTrain(dto);
        return  ResponseEntity.status(HttpStatus.CREATED).body("Train added successfully");
    }

}
