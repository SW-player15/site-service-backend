package com.heritage.site.controller;

import com.heritage.site.model.NearbyPlace;
import com.heritage.site.repository.NearbyPlaceRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/nearby")
@CrossOrigin
public class NearbyPlaceController {

    private final NearbyPlaceRepository nearbyPlaceRepository;

    public NearbyPlaceController(NearbyPlaceRepository nearbyPlaceRepository) {
        this.nearbyPlaceRepository = nearbyPlaceRepository;
    }

    @GetMapping("/{monumentId}")
    public List<NearbyPlace> getNearbyPlaces(@PathVariable Long monumentId) {
        return nearbyPlaceRepository.findByMonumentId(monumentId);
    }

    @PostMapping
    public NearbyPlace addNearbyPlace(@RequestBody NearbyPlace place) {
        return nearbyPlaceRepository.save(place);
    }
}