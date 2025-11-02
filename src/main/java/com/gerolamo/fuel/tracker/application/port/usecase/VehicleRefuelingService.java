package com.gerolamo.fuel.tracker.application.port.usecase;

import com.gerolamo.fuel.tracker.application.port.in.VehicleRefuelingUseCase;
import com.gerolamo.fuel.tracker.application.port.out.VehicleRefuelingRepositoryPort;
import com.gerolamo.fuel.tracker.domain.exception.VehicleRefuelingNotFoundException;
import com.gerolamo.fuel.tracker.domain.model.VehicleRefueling;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleRefuelingService implements VehicleRefuelingUseCase {

  private final VehicleRefuelingRepositoryPort vehicleRefuelingRepository;

  public VehicleRefuelingService(VehicleRefuelingRepositoryPort vehicleRefuelingRepository) {
    this.vehicleRefuelingRepository = vehicleRefuelingRepository;
  }

  @Override
  public VehicleRefueling create(VehicleRefueling vehicleRefueling) {

    return vehicleRefuelingRepository.save(vehicleRefueling);
  }

  @Override
  public VehicleRefueling update(Long id, VehicleRefueling vehicleRefueling) {

    VehicleRefueling existing =
            vehicleRefuelingRepository
            .findById(id)
            .orElseThrow(() -> new VehicleRefuelingNotFoundException(id));

    existing.setPosto(vehicleRefueling.getPosto());
    existing.setLitros(vehicleRefueling.getLitros());
    existing.setPrecoPorLitro(vehicleRefueling.getPrecoPorLitro());
    existing.setValorTotal(vehicleRefueling.getValorTotal());
    existing.setData(vehicleRefueling.getData());
    existing.setVeiculo(vehicleRefueling.getVeiculo());
    existing.setTipoCombustivel(vehicleRefueling.getTipoCombustivel());

    return vehicleRefuelingRepository.save(existing);
  }

  @Override
  public void delete(Long id) {

    if (vehicleRefuelingRepository.findById(id).isPresent()) {
      vehicleRefuelingRepository.deleteById(id);
    } else {
      throw new VehicleRefuelingNotFoundException(id);
    }
  }

  @Override
  public VehicleRefueling findById(Long id) {
    return vehicleRefuelingRepository
        .findById(id)
        .orElseThrow(() -> new VehicleRefuelingNotFoundException(id));
  }

  @Override
  public List<VehicleRefueling> findAll() {


    return vehicleRefuelingRepository.findAll();
  }
}
