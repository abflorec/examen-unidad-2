package com.dbunsalud.domain;

public record PacienteUniversitario(
        String dni,
        String nombres,
        String codigoUniversitario,
        TipoMiembro tipoMiembro) {
}
