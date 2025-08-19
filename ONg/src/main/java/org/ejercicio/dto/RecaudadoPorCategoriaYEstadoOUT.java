package org.ejercicio.dto;

import java.math.BigDecimal;

public class RecaudadoPorCategoriaYEstadoOUT {
    private String categoria;
    private long contadorRecibido;
    private long contadorAssignado;
    private BigDecimal montoTotal;

    public RecaudadoPorCategoriaYEstadoOUT(String categoria, long contadorRecibido, long contadorAssignado, BigDecimal montoTotal) {
        this.categoria = categoria;
        this.contadorRecibido = contadorRecibido;
        this.contadorAssignado = contadorAssignado;
        this.montoTotal = montoTotal;
    }
    public RecaudadoPorCategoriaYEstadoOUT (){}

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public long getContadorRecibido() {
        return contadorRecibido;
    }

    public void setContadorRecibido(long contadorRecibido) {
        this.contadorRecibido = contadorRecibido;
    }

    public long getContadorAssignado() {
        return contadorAssignado;
    }

    public void setContadorAssignado(long contadorAssignado) {
        this.contadorAssignado = contadorAssignado;
    }

    public BigDecimal getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(BigDecimal montoTotal) {
        this.montoTotal = montoTotal;
    }
}
