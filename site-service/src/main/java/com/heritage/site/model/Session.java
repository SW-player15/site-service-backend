package com.heritage.site.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "sessions")
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firebaseUid;
    private Long monumentId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Boolean isActive;

    @PrePersist
    public void prePersist() {
        this.startTime = LocalDateTime.now();
        this.isActive = true;
    }
}