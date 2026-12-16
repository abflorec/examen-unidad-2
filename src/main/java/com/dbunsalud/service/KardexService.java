package com.dbunsalud.service;

import com.dbunsalud.domain.Lote;
import com.dbunsalud.domain.MovimientoKardex;
import com.dbunsalud.domain.SenalVencimiento;
import com.dbunsalud.domain.SugerenciaReabastecimiento;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class KardexService {

    public static final String ENTRADA = "ENTRADA";
    public static final String SALIDA = "SALIDA";
    public static final String NIVEL_CRITICO = "CRITICO";
    public static final String NIVEL_ALTO = "ALTO";
    public static final String NIVEL_MEDIO = "MEDIO";
    public static final int DIAS_ALERTA_REABASTECIMIENTO = 30;

    private final Map<String, List<Lote>> lotesPorMedicamento = new HashMap<>();
    private final Map<String, String> nombresMedicamentos = new LinkedHashMap<>();
    private final Map<String, Integer> stockMinimo = new HashMap<>();
    private final List<MovimientoKardex> movimientos = new ArrayList<>();
    private final LocalDate fechaReferencia;

    public KardexService() {
        this(LocalDate.now());
    }

    public KardexService(LocalDate fechaReferencia) {
        if (fechaReferencia == null) {
            throw new IllegalArgumentException("La fecha de referencia es obligatoria");
        }
        this.fechaReferencia = fechaReferencia;
    }

    public void registrarMedicamento(String codigoMedicamento, String nombreMedicamento) {
        validarMedicamento(codigoMedicamento, nombreMedicamento);
        nombresMedicamentos.putIfAbsent(codigoMedicamento, nombreMedicamento);
    }

    public MovimientoKardex registrarEntrada(String codigoMedicamento, String nombreMedicamento,
                                             String codigoLote, LocalDate fechaVencimiento,
                                             int cantidad, String motivo) {
        validarMedicamento(codigoMedicamento, nombreMedicamento);
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad de entrada debe ser mayor a cero");
        }
        if (motivo == null || motivo.trim().isEmpty()) {
            motivo = "Entrada de inventario";
        }

        List<Lote> lotes = lotesPorMedicamento.computeIfAbsent(codigoMedicamento, k -> new ArrayList<>());
        Optional<Lote> existente = lotes.stream()
                .filter(l -> l.getCodigoLote().equals(codigoLote))
                .findFirst();

        if (existente.isPresent()) {
            Lote lote = existente.get();
            if (!lote.getFechaVencimiento().equals(fechaVencimiento)) {
                throw new IllegalArgumentException("El lote " + codigoLote + " ya existe con otra fecha de vencimiento");
            }
            lote.agregar(cantidad);
        } else {
            lotes.add(new Lote(codigoLote, codigoMedicamento, nombreMedicamento, fechaVencimiento, cantidad));
        }

        nombresMedicamentos.putIfAbsent(codigoMedicamento, nombreMedicamento);
        int saldo = consultarStock(codigoMedicamento);
        MovimientoKardex movimiento = new MovimientoKardex(
                fechaReferencia, ENTRADA, codigoMedicamento, codigoLote, cantidad, saldo, motivo);
        movimientos.add(movimiento);
        return movimiento;
    }

    public List<MovimientoKardex> registrarSalida(String codigoMedicamento, int cantidad, String motivo) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad de salida debe ser mayor a cero");
        }
        if (motivo == null || motivo.trim().isEmpty()) {
            motivo = "Salida de inventario";
        }

        List<Lote> disponibles = lotesDisponibles(codigoMedicamento);
        int stockDisponible = disponibles.stream().mapToInt(Lote::getCantidadActual).sum();
        if (stockDisponible < cantidad) {
            throw new StockInsuficienteException("Stock insuficiente para " + codigoMedicamento
                    + ": disponible " + stockDisponible + ", solicitado " + cantidad);
        }

        int restante = cantidad;
        List<MovimientoKardex> resultado = new ArrayList<>();
        for (Lote lote : disponibles) {
            if (restante == 0) {
                break;
            }
            int consumir = Math.min(restante, lote.getCantidadActual());
            lote.retirar(consumir);
            restante -= consumir;
            MovimientoKardex movimiento = new MovimientoKardex(
                    fechaReferencia, SALIDA, codigoMedicamento, lote.getCodigoLote(),
                    consumir, consultarStock(codigoMedicamento), motivo);
            movimientos.add(movimiento);
            resultado.add(movimiento);
        }
        return resultado;
    }

    public List<SenalVencimiento> senalesVencimiento(int dias) {
        if (dias < 0) {
            throw new IllegalArgumentException("Los días de alerta no pueden ser negativos");
        }
        return lotesPorMedicamento.values().stream()
                .flatMap(List::stream)
                .filter(l -> l.getCantidadActual() > 0 && l.venceEn(fechaReferencia, dias))
                .sorted(Comparator.comparing(Lote::getFechaVencimiento).thenComparing(Lote::getCodigoLote))
                .map(l -> {
                    long diasParaVencer = ChronoUnit.DAYS.between(fechaReferencia, l.getFechaVencimiento());
                    return new SenalVencimiento(
                            l.getCodigoMedicamento(), l.getNombreMedicamento(), l.getCodigoLote(),
                            l.getFechaVencimiento(), diasParaVencer, l.getCantidadActual(),
                            nivelAlerta(diasParaVencer));
                })
                .toList();
    }

    public List<SugerenciaReabastecimiento> sugerenciasReabastecimiento() {
        Map<String, String> motivos = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry : stockMinimo.entrySet()) {
            if (consultarStock(entry.getKey()) < entry.getValue()) {
                motivos.put(entry.getKey(), "Stock por debajo del mínimo");
            }
        }
        for (SenalVencimiento senal : senalesVencimiento(DIAS_ALERTA_REABASTECIMIENTO)) {
            motivos.putIfAbsent(senal.codigoMedicamento(), "Lote próximo a vencer");
        }
        return motivos.entrySet().stream()
                .map(entry -> new SugerenciaReabastecimiento(
                        entry.getKey(),
                        nombresMedicamentos.getOrDefault(entry.getKey(), entry.getKey()),
                        consultarStock(entry.getKey()),
                        stockMinimo.getOrDefault(entry.getKey(), 0),
                        entry.getValue()))
                .toList();
    }

    public int consultarStock(String codigoMedicamento) {
        return lotesPorMedicamento.getOrDefault(codigoMedicamento, List.of()).stream()
                .mapToInt(Lote::getCantidadActual)
                .sum();
    }

    public int consultarStockDisponible(String codigoMedicamento) {
        return lotesDisponibles(codigoMedicamento).stream()
                .mapToInt(Lote::getCantidadActual)
                .sum();
    }

    public int consultarStockLote(String codigoMedicamento, String codigoLote) {
        return lotesPorMedicamento.getOrDefault(codigoMedicamento, List.of()).stream()
                .filter(l -> l.getCodigoLote().equals(codigoLote))
                .mapToInt(Lote::getCantidadActual)
                .findFirst()
                .orElse(0);
    }

    public List<Lote> consultarLotes(String codigoMedicamento) {
        return List.copyOf(lotesPorMedicamento.getOrDefault(codigoMedicamento, List.of()));
    }

    public void configurarStockMinimo(String codigoMedicamento, int minimo) {
        if (minimo < 0) {
            throw new IllegalArgumentException("El stock mínimo no puede ser negativo");
        }
        stockMinimo.put(codigoMedicamento, minimo);
    }

    public List<String> medicamentosBajoStockMinimo() {
        return stockMinimo.entrySet().stream()
                .filter(e -> consultarStock(e.getKey()) < e.getValue())
                .map(Map.Entry::getKey)
                .toList();
    }

    public List<MovimientoKardex> getMovimientos() {
        return Collections.unmodifiableList(movimientos);
    }

    public String getNombreMedicamento(String codigoMedicamento) {
        return nombresMedicamentos.get(codigoMedicamento);
    }

    public LocalDate getFechaReferencia() {
        return fechaReferencia;
    }

    private List<Lote> lotesDisponibles(String codigoMedicamento) {
        return lotesPorMedicamento.getOrDefault(codigoMedicamento, List.of()).stream()
                .filter(l -> l.getCantidadActual() > 0 && !l.estaVencido(fechaReferencia))
                .sorted(Comparator.comparing(Lote::getFechaVencimiento).thenComparing(Lote::getCodigoLote))
                .toList();
    }

    private static String nivelAlerta(long diasParaVencer) {
        if (diasParaVencer <= 15) {
            return NIVEL_CRITICO;
        }
        if (diasParaVencer <= 30) {
            return NIVEL_ALTO;
        }
        return NIVEL_MEDIO;
    }

    private void validarMedicamento(String codigoMedicamento, String nombreMedicamento) {
        if (codigoMedicamento == null || codigoMedicamento.trim().isEmpty()) {
            throw new IllegalArgumentException("El código del medicamento es obligatorio");
        }
        if (nombreMedicamento == null || nombreMedicamento.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del medicamento es obligatorio");
        }
    }
}
