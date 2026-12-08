package com.example.Nestmate.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "landlord")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Landlord {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "landlord_seq")
    @SequenceGenerator(name = "landlord_seq", sequenceName = "landlord_seq", allocationSize = 1)
    @Column(name = "landlord_id")
    private Long landlordId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String phone;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id")
    private Location location;
}
