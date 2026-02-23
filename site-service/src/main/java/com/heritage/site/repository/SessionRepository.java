package com.heritage.site.repository;

import com.heritage.site.model.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SessionRepository extends JpaRepository<Session, Long> {
    Optional<Session> findByFirebaseUidAndIsActiveTrue(String firebaseUid);
}