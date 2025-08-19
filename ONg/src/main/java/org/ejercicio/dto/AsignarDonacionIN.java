package org.ejercicio.dto;

import java.time.LocalDateTime;

public class AsignarDonacionIN {
    private long idDonacion;
    private LocalDateTime fechaAsignacion;
    private String notes;

    public AsignarDonacionIN(long idDonacion, LocalDateTime fechaAsignacion, String notes) {
        this.idDonacion = idDonacion;
        this.fechaAsignacion = fechaAsignacion;
        this.notes = notes;
    }

    public AsignarDonacionIN(){}

    public long getIdDonacion() {
        return idDonacion;
    }

    public void setIdDonacion(long idDonacion) {
        this.idDonacion = idDonacion;
    }

    public LocalDateTime getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(LocalDateTime fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
