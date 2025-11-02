package com.gerolamo.fuel.tracker.application.port.out;

import com.gerolamo.fuel.tracker.domain.model.VehicleRefueling;

import java.util.List;
import java.util.Optional;

public interface VehicleRefuelingRepositoryPort {

    VehicleRefueling save(VehicleRefueling vehicleRefueling);

    void deleteById(Long id);

    Optional<VehicleRefueling> findById(Long id);

    List<VehicleRefueling> findAll();
}
