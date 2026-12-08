package com.example.Nestmate.repository;

import com.example.Nestmate.entity.House;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HouseRepository extends JpaRepository<House, Long> {

    List<House> findByLandlordLandlordId(Long landlordId);

    List<House> findByLocationLocationId(Long locationId);
}
