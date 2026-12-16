package com.dbunsalud.domain;

public record SugerenciaReabastecimiento(
        String codigoMedicamento,
        String nombreMedicamento,
        int stockActual,
        int stockMinimo,
        String motivo) {
}
