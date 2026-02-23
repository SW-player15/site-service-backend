package com.heritage.site.service;

import com.heritage.site.dto.SessionResponse;
import com.heritage.site.model.NearbyPlace;
import com.heritage.site.model.Session;
import com.heritage.site.repository.NearbyPlaceRepository;
import com.heritage.site.repository.SessionRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SessionService {

    private final SessionRepository sessionRepository;
    private final NearbyPlaceRepository nearbyPlaceRepository;

    public SessionService(SessionRepository sessionRepository,
                          NearbyPlaceRepository nearbyPlaceRepository) {
        this.sessionRepository = sessionRepository;
        this.nearbyPlaceRepository = nearbyPlaceRepository;
    }

    public Session startSession(String firebaseUid, Long monumentId) {
        sessionRepository.findByFirebaseUidAndIsActiveTrue(firebaseUid)
                .ifPresent(existing -> {
                    existing.setIsActive(false);
                    existing.setEndTime(LocalDateTime.now());
                    sessionRepository.save(existing);
                });

        Session session = new Session();
        session.setFirebaseUid(firebaseUid);
        session.setMonumentId(monumentId);
        return sessionRepository.save(session);
    }

    public SessionResponse endSession(String firebaseUid) {
        Session session = sessionRepository
                .findByFirebaseUidAndIsActiveTrue(firebaseUid)
                .orElseThrow(() -> new RuntimeException("No active session found"));

        session.setIsActive(false);
        session.setEndTime(LocalDateTime.now());
        sessionRepository.save(session);

        Long monumentId = session.getMonumentId();
        List<NearbyPlace> restaurants = nearbyPlaceRepository
                .findByMonumentIdAndType(monumentId, "restaurant");
        List<NearbyPlace> hotels = nearbyPlaceRepository
                .findByMonumentIdAndType(monumentId, "hotel");
        List<NearbyPlace> touristSites = nearbyPlaceRepository
                .findByMonumentIdAndType(monumentId, "tourist_site");

        return new SessionResponse(session, restaurants, hotels, touristSites);
    }
}