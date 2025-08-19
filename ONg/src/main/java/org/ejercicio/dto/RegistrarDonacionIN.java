package org.ejercicio.dto;

import org.ejercicio.enums.DonorTypes;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class RegistrarDonacionIN {
    private String nombre;
    private DonorTypes tipoDonante;
    private BigDecimal monto;
    private LocalDateTime fechaDonacion;
    private String categoria;

    public RegistrarDonacionIN(String nombre, DonorTypes tipoDonante, BigDecimal monto, LocalDateTime fechaDonacion, String categoria) {
        this.nombre = nombre;
        this.tipoDonante = tipoDonante;
        this.monto = monto;
        this.fechaDonacion = fechaDonacion;
        this.categoria = categoria;
    }

    public RegistrarDonacionIN(){}

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public DonorTypes getTipoDonante() {
        return tipoDonante;
    }

    public void setTipoDonante(DonorTypes tipoDonante) {
        this.tipoDonante = tipoDonante;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public LocalDateTime getFechaDonacion() {
        return fechaDonacion;
    }

    public void setFechaDonacion(LocalDateTime fechaDonacion) {
        this.fechaDonacion = fechaDonacion;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
