package com.dbunsalud.domain;

import java.time.LocalDate;

public record Admision(
        String id,
        PacienteUniversitario paciente,
        LocalDate fecha,
        String enfermero,
        String motivoConsulta,
        Estado estado) {

    public enum Estado {
        ADMITIDO
    }
}
