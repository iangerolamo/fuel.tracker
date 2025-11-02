package com.gerolamo.fuel.tracker.adapters.out.persistence.vehiclerefueling;

import com.gerolamo.fuel.tracker.application.port.out.VehicleRefuelingRepositoryPort;
import com.gerolamo.fuel.tracker.domain.model.VehicleRefueling;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class VehicleRefuelingRepositoryAdapter implements VehicleRefuelingRepositoryPort {

  private final VehicleRefuelingJpaRepository vehicleRefuelingJpaRepository;

  public VehicleRefuelingRepositoryAdapter(VehicleRefuelingJpaRepository vehicleRefuelingJpaRepository) {
    this.vehicleRefuelingJpaRepository = vehicleRefuelingJpaRepository;
  }

  private VehicleRefuelingJpaEntity toEntity(VehicleRefueling vehicleRefueling) {
    VehicleRefuelingJpaEntity entity = new VehicleRefuelingJpaEntity();
    entity.setId(vehicleRefueling.getId());
    entity.setData(vehicleRefueling.getData());
    entity.setLitros(vehicleRefueling.getLitros());
    entity.setValorTotal(vehicleRefueling.getValorTotal());
    entity.setPosto(vehicleRefueling.getPosto());
    entity.setPrecoPorLitro(vehicleRefueling.getPrecoPorLitro());
    entity.setVeiculo(vehicleRefueling.getVeiculo());
    entity.setTipoCombustivel(vehicleRefueling.getTipoCombustivel());
    return entity;
  }

  private VehicleRefueling toDomain(VehicleRefuelingJpaEntity entity) {

    VehicleRefueling vehicleRefueling = new VehicleRefueling();
    vehicleRefueling.setId(entity.getId());
    vehicleRefueling.setVeiculo(entity.getVeiculo());
    vehicleRefueling.setTipoCombustivel(entity.getTipoCombustivel());
    vehicleRefueling.setValorTotal(entity.getValorTotal());
    vehicleRefueling.setData(entity.getData());
    vehicleRefueling.setLitros(entity.getLitros());
    vehicleRefueling.setPrecoPorLitro(entity.getPrecoPorLitro());
    vehicleRefueling.setPosto(entity.getPosto());
    return vehicleRefueling;
  }

  @Override
  public VehicleRefueling save(VehicleRefueling vehicleRefueling) {

    VehicleRefuelingJpaEntity entity = toEntity(vehicleRefueling);

    VehicleRefuelingJpaEntity savedEntity = vehicleRefuelingJpaRepository.save(entity);

    return toDomain(savedEntity);
  }


  @Override
  public void deleteById(Long id) {

    vehicleRefuelingJpaRepository.deleteById(id);
  }

  @Override
  public Optional<VehicleRefueling> findById(Long id) {

    Optional<VehicleRefuelingJpaEntity> optionalEntity = vehicleRefuelingJpaRepository.findById(id);

    if (optionalEntity.isPresent()) {
      VehicleRefueling vehicleRefueling = toDomain(optionalEntity.get());
      return Optional.of(vehicleRefueling);
    } else {
      return Optional.empty();
    }

  }

  @Override
  public List<VehicleRefueling> findAll() {

    List<VehicleRefuelingJpaEntity> entities = vehicleRefuelingJpaRepository.findAll();

    List<VehicleRefueling> vehicleRefuelings = new ArrayList<>();
    for (VehicleRefuelingJpaEntity entity : entities) {
      vehicleRefuelings.add(toDomain(entity));
    }
    return vehicleRefuelings;
  }
}
