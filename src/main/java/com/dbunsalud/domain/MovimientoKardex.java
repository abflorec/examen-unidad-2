package com.dbunsalud.domain;

import java.time.LocalDate;

public record MovimientoKardex(
        LocalDate fecha,
        String tipo,
        String codigoMedicamento,
        String codigoLote,
        int cantidad,
        int saldo,
        String motivo) {
}
