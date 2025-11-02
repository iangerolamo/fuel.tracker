package com.gerolamo.fuel.tracker.adapters.out.persistence.vehiclerefueling;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "vehicle_refueling")
public class VehicleRefuelingJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String posto;
  private double valorTotal;
  private double litros;
  private double precoPorLitro;
  private String tipoCombustivel;
  private LocalDate data;
  private String veiculo;

  public VehicleRefuelingJpaEntity() {}

  public VehicleRefuelingJpaEntity(
      Long id,
      String posto,
      double valorTotal,
      double litros,
      double precoPorLitro,
      String tipoCombustivel,
      LocalDate data,
      String veiculo) {
    this.id = id;
    this.posto = posto;
    this.valorTotal = valorTotal;
    this.litros = litros;
    this.precoPorLitro = precoPorLitro;
    this.tipoCombustivel = tipoCombustivel;
    this.data = data;
    this.veiculo = veiculo;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getPosto() {
    return posto;
  }

  public void setPosto(String posto) {
    this.posto = posto;
  }

  public double getValorTotal() {
    return valorTotal;
  }

  public void setValorTotal(double valorTotal) {
    this.valorTotal = valorTotal;
  }

  public double getLitros() {
    return litros;
  }

  public void setLitros(double litros) {
    this.litros = litros;
  }

  public double getPrecoPorLitro() {
    return precoPorLitro;
  }

  public void setPrecoPorLitro(double precoPorLitro) {
    this.precoPorLitro = precoPorLitro;
  }

  public String getTipoCombustivel() {
    return tipoCombustivel;
  }

  public void setTipoCombustivel(String tipoCombustivel) {
    this.tipoCombustivel = tipoCombustivel;
  }

  public LocalDate getData() {
    return data;
  }

  public void setData(LocalDate data) {
    this.data = data;
  }

  public String getVeiculo() {
    return veiculo;
  }

  public void setVeiculo(String veiculo) {
    this.veiculo = veiculo;
  }
}
