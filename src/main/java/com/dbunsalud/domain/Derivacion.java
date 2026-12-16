package com.dbunsalud.domain;

import java.time.LocalDate;

public record Derivacion(
        String id,
        String dniPaciente,
        String medicoOrigen,
        Especialidad especialidadOrigen,
        Especialidad especialidadDestino,
        String motivo,
        PrioridadDerivacion prioridad,
        LocalDate fecha,
        Estado estado) {

    public enum Estado {
        PENDIENTE,
        ACEPTADA
    }
}
