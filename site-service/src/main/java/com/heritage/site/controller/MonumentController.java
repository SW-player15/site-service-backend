package com.heritage.site.controller;

import com.heritage.site.model.Monument;
import com.heritage.site.service.MonumentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/monuments")
@CrossOrigin
public class MonumentController {

    private final MonumentService monumentService;

    public MonumentController(MonumentService monumentService) {
        this.monumentService = monumentService;
    }

    @PostMapping
    public Monument addMonument(@RequestBody Monument monument) {
        return monumentService.addMonument(monument);
    }

    @GetMapping("/{id}")
    public Monument getMonument(@PathVariable Long id) {
        return monumentService.getMonument(id);
    }

    @GetMapping
    public List<Monument> getAllMonuments() {
        return monumentService.getAllMonuments();
    }

    @GetMapping("/city/{city}")
    public List<Monument> getByCity(@PathVariable String city) {
        return monumentService.getByCity(city);
    }

    @PutMapping("/{id}")
    public Monument updateMonument(@PathVariable Long id,
                                   @RequestBody Monument updated) {
        Monument existing = monumentService.getMonument(id);
        existing.setPhotoUrls(updated.getPhotoUrls());
        existing.setVideoUrl(updated.getVideoUrl());
        return monumentService.addMonument(existing);
    }
}