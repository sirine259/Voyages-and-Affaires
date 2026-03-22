package com.esprit.voyagesaffaires.matching.service;

import com.esprit.voyagesaffaires.matching.dto.SimpleTravelDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "travel-service", url = "http://localhost:8083")
public interface TravelServiceClient {

    @GetMapping("/api/travels/{id}")
    SimpleTravelDTO getTravelById(@PathVariable("id") Long id);

    @GetMapping("/api/travels/available")
    List<SimpleTravelDTO> getAllAvailableTravels();

    @GetMapping("/api/travels")
    List<SimpleTravelDTO> getAllTravels();
}
