package com.gerolamo.fuel.tracker.domain.model;

import java.time.LocalDate;

public class VehicleRefueling {

    private Long id;
    private String posto;
    private double valorTotal;
    private double litros;
    private double precoPorLitro;
    private String tipoCombustivel;
    private LocalDate data;
    private String veiculo;

    public VehicleRefueling() {
    }

    public VehicleRefueling(Long id,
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

    public String getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(String veiculo) {
        this.veiculo = veiculo;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getTipoCombustivel() {
        return tipoCombustivel;
    }

    public void setTipoCombustivel(String tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }

    public double getPrecoPorLitro() {
        return precoPorLitro;
    }

    public void setPrecoPorLitro(double precoPorLitro) {
        this.precoPorLitro = precoPorLitro;
    }

    public double getLitros() {
        return litros;
    }

    public void setLitros(double litros) {
        this.litros = litros;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getPosto() {
        return posto;
    }

    public void setPosto(String posto) {
        this.posto = posto;
    }

    @Override
    public String toString() {
        return "Abastecimento{" +
                "id=" + id +
                "posto='" + posto + '\'' +
                ", valorTotal=" + valorTotal +
                ", litros=" + litros +
                ", precoPorLitro=" + precoPorLitro +
                ", tipoCombustivel='" + tipoCombustivel + '\'' +
                ", data=" + data +
                ", veiculo='" + veiculo + '\'' +
                '}';
    }
}
