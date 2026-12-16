package com.dbunsalud.domain;

import java.time.LocalDate;

public record SenalVencimiento(
        String codigoMedicamento,
        String nombreMedicamento,
        String codigoLote,
        LocalDate fechaVencimiento,
        long diasParaVencer,
        int cantidadActual,
        String nivel) {
}
