package com.heritage.site.repository;

import com.heritage.site.model.Monument;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MonumentRepository extends JpaRepository<Monument, Long> {
    List<Monument> findByCity(String city);
}