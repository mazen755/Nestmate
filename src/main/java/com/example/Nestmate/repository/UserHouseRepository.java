package com.example.Nestmate.repository;

import com.example.Nestmate.entity.UserHouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserHouseRepository extends JpaRepository<UserHouse, UserHouse.UserHouseId> {

    List<UserHouse> findByUserUserId(Long userId);

    List<UserHouse> findByHouseHouseId(Long houseId);
}
