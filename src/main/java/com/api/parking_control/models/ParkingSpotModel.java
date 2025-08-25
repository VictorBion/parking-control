package com.api.parking_control.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "TB_PARKING_SPOT")
public class ParkingSpotModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(unique = true, length = 10)
    private String parkingSpotNumber;

    @Column(unique = true, length = 7)
    private String licensePlateCar;

    @Column(length = 70)
    private String brandCar;

    @Column(length = 70)
    private String modelCar;

    @Column(length = 70)
    private String colorCar;


    private LocalDateTime resgistrationDate;

    @Column(length = 130)
    private String responsibleName;

    @Column(length = 30)
    private String apartment;

    @Column(length = 30)
    private String block;
}
