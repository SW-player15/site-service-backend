package com.heritage.site.repository;

import com.heritage.site.model.NearbyPlace;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NearbyPlaceRepository extends JpaRepository<NearbyPlace, Long> {
    List<NearbyPlace> findByMonumentId(Long monumentId);
    List<NearbyPlace> findByMonumentIdAndType(Long monumentId, String type);
}