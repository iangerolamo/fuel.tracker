package com.gerolamo.fuel.tracker.adapters.in.rest;

import com.gerolamo.fuel.tracker.application.port.in.VehicleRefuelingUseCase;
import com.gerolamo.fuel.tracker.domain.model.VehicleRefueling;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicle_refueling")
public class VehicleRefuelingController {

  private final VehicleRefuelingUseCase vehicleRefuelingUseCase;

  public VehicleRefuelingController(VehicleRefuelingUseCase vehicleRefuelingUseCase) {
    this.vehicleRefuelingUseCase = vehicleRefuelingUseCase;
  }

  @PostMapping
  public ResponseEntity<VehicleRefueling> create(@RequestBody VehicleRefueling vehicleRefueling) {
    return ResponseEntity.ok(vehicleRefuelingUseCase.create(vehicleRefueling));
  }

  @GetMapping("/{id}")
  public ResponseEntity<VehicleRefueling> findById(@PathVariable Long id) {

    return ResponseEntity.ok(vehicleRefuelingUseCase.findById(id));
  }

  @GetMapping
  public ResponseEntity<List<VehicleRefueling>> findAll() {
    return ResponseEntity.ok(vehicleRefuelingUseCase.findAll());
  }

  @PutMapping("/{id}")
  public ResponseEntity<VehicleRefueling> update(
      @PathVariable Long id, @RequestBody VehicleRefueling vehicleRefueling) {
    return ResponseEntity.ok(vehicleRefuelingUseCase.update(id, vehicleRefueling));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteById(@PathVariable Long id) {
      vehicleRefuelingUseCase.delete(id);
      return ResponseEntity.noContent().build();
  }

}
