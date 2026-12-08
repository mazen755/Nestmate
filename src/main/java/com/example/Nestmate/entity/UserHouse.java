package com.example.Nestmate.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Entity
@Table(name = "user_house")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@IdClass(UserHouse.UserHouseId.class)
public class UserHouse {

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "house_id", nullable = false)
    private House house;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserHouseId implements Serializable {
        private Long user;
        private Long house;
    }
}
