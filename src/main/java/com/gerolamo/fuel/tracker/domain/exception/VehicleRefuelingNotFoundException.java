package com.gerolamo.fuel.tracker.domain.exception;

public class VehicleRefuelingNotFoundException extends RuntimeException {
  public VehicleRefuelingNotFoundException(Long id) {

    super("Vehicle refueling not found with id: " + id);
  }
}
