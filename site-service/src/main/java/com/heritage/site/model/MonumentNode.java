package com.heritage.site.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "monument_nodes")
public class MonumentNode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long monumentId;

    private String name;

    @Column(length = 2000)
    private String description;

    @Column(length = 5000)
    private String history;

    @Column(length = 500)
    private String prompt;

    private Double latitude;
    private Double longitude;

    @Column(length = 2000)
    private String photoUrls;

    private String videoUrl;

    @Column(length = 1000)
    private String navigationInfo;
}