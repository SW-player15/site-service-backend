package com.heritage.site.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "nearby_places")
public class NearbyPlace {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long monumentId;
    private String name;
    private String type;
    private Double distanceKm;
    private Double latitude;
    private Double longitude;

    @Column(length = 500)
    private String reason;
}