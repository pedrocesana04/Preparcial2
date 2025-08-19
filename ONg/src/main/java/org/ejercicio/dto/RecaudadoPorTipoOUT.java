package org.ejercicio.dto;

import org.ejercicio.enums.DonorTypes;

import java.math.BigDecimal;

public class RecaudadoPorTipoOUT {
    private DonorTypes tipoDonante;
    private long donaciones;
    private BigDecimal montoTotal;

    public RecaudadoPorTipoOUT(DonorTypes tipoDonante, long donaciones, BigDecimal montoTotal) {
        this.tipoDonante = tipoDonante;
        this.donaciones = donaciones;
        this.montoTotal = montoTotal;
    }

    public RecaudadoPorTipoOUT(){}

    public DonorTypes getTipoDonante() {
        return tipoDonante;
    }

    public void setTipoDonante(DonorTypes tipoDonante) {
        this.tipoDonante = tipoDonante;
    }

    public long getDonaciones() {
        return donaciones;
    }

    public void setDonaciones(long donaciones) {
        this.donaciones = donaciones;
    }

    public BigDecimal getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(BigDecimal montoTotal) {
        this.montoTotal = montoTotal;
    }
}
