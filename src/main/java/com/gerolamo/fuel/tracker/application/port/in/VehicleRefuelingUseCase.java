package com.gerolamo.fuel.tracker.application.port.in;

import com.gerolamo.fuel.tracker.domain.model.VehicleRefueling;

import java.util.List;

public interface VehicleRefuelingUseCase {

    VehicleRefueling create(VehicleRefueling vehicleRefueling);

    VehicleRefueling update(Long id, VehicleRefueling vehicleRefueling);

    void delete(Long id);

    VehicleRefueling findById(Long id);

    List<VehicleRefueling> findAll();
}
