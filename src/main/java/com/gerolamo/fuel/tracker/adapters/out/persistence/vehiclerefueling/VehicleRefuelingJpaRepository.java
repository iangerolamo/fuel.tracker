package com.gerolamo.fuel.tracker.adapters.out.persistence.vehiclerefueling;

import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRefuelingJpaRepository
    extends JpaRepository<VehicleRefuelingJpaEntity, Long> {}
