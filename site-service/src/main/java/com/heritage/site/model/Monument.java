package com.heritage.site.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "monuments")
public class Monument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 2000)
    private String description;

    @Column(length = 5000)
    private String history;

    @Column(length = 500)
    private String prompt;

    private String city;
    private String state;

    private Double latitude;
    private Double longitude;

    @Column(length = 2000)
    private String photoUrls;

    private String videoUrl;

    @Column(length = 1000)
    private String navigationInfo;

    private String helplineNumber;
}