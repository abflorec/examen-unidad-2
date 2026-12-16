package com.dbunsalud.domain;

import java.time.LocalDate;

public class Lote {

    private final String codigoLote;
    private final String codigoMedicamento;
    private final String nombreMedicamento;
    private final LocalDate fechaVencimiento;
    private int cantidadActual;

    public Lote(String codigoLote, String codigoMedicamento, String nombreMedicamento,
                LocalDate fechaVencimiento, int cantidadInicial) {
        if (esVacio(codigoLote) || esVacio(codigoMedicamento) || esVacio(nombreMedicamento)) {
            throw new IllegalArgumentException("Codigo de lote, medicamento y nombre son obligatorios");
        }
        if (fechaVencimiento == null) {
            throw new IllegalArgumentException("La fecha de vencimiento es obligatoria");
        }
        if (cantidadInicial <= 0) {
            throw new IllegalArgumentException("La cantidad inicial debe ser mayor a cero");
        }
        this.codigoLote = codigoLote;
        this.codigoMedicamento = codigoMedicamento;
        this.nombreMedicamento = nombreMedicamento;
        this.fechaVencimiento = fechaVencimiento;
        this.cantidadActual = cantidadInicial;
    }

    public void agregar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a agregar debe ser mayor a cero");
        }
        cantidadActual += cantidad;
    }

    public void retirar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a retirar debe ser mayor a cero");
        }
        if (cantidad > cantidadActual) {
            throw new IllegalArgumentException("Cantidad insuficiente en el lote " + codigoLote);
        }
        cantidadActual -= cantidad;
    }

    public boolean estaVencido(LocalDate fechaCorte) {
        return fechaVencimiento.isBefore(fechaCorte);
    }

    public boolean venceEn(LocalDate fechaCorte, int dias) {
        return !estaVencido(fechaCorte) && !fechaVencimiento.isAfter(fechaCorte.plusDays(dias));
    }

    public String getCodigoLote() {
        return codigoLote;
    }

    public String getCodigoMedicamento() {
        return codigoMedicamento;
    }

    public String getNombreMedicamento() {
        return nombreMedicamento;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public int getCantidadActual() {
        return cantidadActual;
    }

    private static boolean esVacio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}
