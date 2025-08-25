package com.api.parking_control.dto;

import jakarta.validation.constraints.NotBlank;
import org.aspectj.weaver.ast.Not;

public record ParkingSpotDto(


        String parkingSpotNumber,

        String licensePlateCar,

        String brandCar,

        String modelCar,

        String colorCar,

        String responsibleName,

        String apartment,

        String block
) {
}
