package com.example.Nestmate.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "location")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "location_seq")
    @SequenceGenerator(name = "location_seq", sequenceName = "location_seq", allocationSize = 1)
    @Column(name = "location_id")
    private Long locationId;

    @Column(nullable = false)
    private String name;

    private String address;

    private String description;

    private String city;

    private String country;

    private Double longitude;

    private Double latitude;
}
