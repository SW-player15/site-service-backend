package com.heritage.site.repository;

import com.heritage.site.model.MonumentNode;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MonumentNodeRepository extends JpaRepository<MonumentNode, Long> {
    List<MonumentNode> findByMonumentId(Long monumentId);
}