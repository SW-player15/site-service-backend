package com.heritage.site.service;

import com.heritage.site.model.Monument;
import com.heritage.site.repository.MonumentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MonumentService {

    private final MonumentRepository monumentRepository;

    public MonumentService(MonumentRepository monumentRepository) {
        this.monumentRepository = monumentRepository;
    }

    public Monument addMonument(Monument monument) {
        return monumentRepository.save(monument);
    }

    public Monument getMonument(Long id) {
        return monumentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Monument not found"));
    }

    public List<Monument> getAllMonuments() {
        return monumentRepository.findAll();
    }

    public List<Monument> getByCity(String city) {
        return monumentRepository.findByCity(city);
    }
}