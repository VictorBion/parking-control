package com.api.parking_control.repositories;

import com.api.parking_control.models.ParkingSpotModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ParkingSpotRepository extends JpaRepository<ParkingSpotModel, UUID> {


    boolean existsByLicensePlateCar(String licensePlateCar);

    boolean existsByParkingSpotNumber(String spotNumber);

    boolean existsByApartmentAndBlock(String apartment, String block);



}
