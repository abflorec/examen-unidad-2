package com.dbunsalud.service;

import com.dbunsalud.domain.Derivacion;
import com.dbunsalud.domain.Especialidad;
import com.dbunsalud.domain.PrioridadDerivacion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DerivacionService {

    private final AdmisionService admisionService;
    private final LocalDate fechaReferencia;
    private final List<Derivacion> derivaciones = new ArrayList<>();
    private int contador = 0;

    public DerivacionService(AdmisionService admisionService, LocalDate fechaReferencia) {
        if (admisionService == null) {
            throw new IllegalArgumentException("El servicio de admisión es obligatorio");
        }
        if (fechaReferencia == null) {
            throw new IllegalArgumentException("La fecha de referencia es obligatoria");
        }
        this.admisionService = admisionService;
        this.fechaReferencia = fechaReferencia;
    }

    public Derivacion registrarDerivacion(String dniPaciente, String medicoOrigen,
                                          Especialidad especialidadOrigen, Especialidad especialidadDestino,
                                          String motivo, PrioridadDerivacion prioridad) {
        if (esVacio(dniPaciente) || !admisionService.estaAdmitido(dniPaciente)) {
            throw new ValidacionDerivacionException(
                    "El paciente no está admitido en el servicio médico de DBUN-Salud");
        }
        if (esVacio(medicoOrigen)) {
            throw new ValidacionDerivacionException("El médico que deriva es obligatorio");
        }
        if (especialidadOrigen == null || especialidadDestino == null) {
            throw new ValidacionDerivacionException(
                    "La especialidad de origen y la especialidad de destino son obligatorias");
        }
        if (especialidadOrigen == especialidadDestino) {
            throw new ValidacionDerivacionException(
                    "La especialidad de destino debe ser diferente a la especialidad de origen");
        }
        if (esVacio(motivo)) {
            throw new ValidacionDerivacionException("El motivo de la derivación es obligatorio");
        }
        PrioridadDerivacion prioridadFinal = prioridad == null ? PrioridadDerivacion.NORMAL : prioridad;

        contador++;
        String id = String.format("DER-%03d", contador);
        Derivacion derivacion = new Derivacion(
                id, dniPaciente, medicoOrigen, especialidadOrigen, especialidadDestino,
                motivo, prioridadFinal, fechaReferencia, Derivacion.Estado.PENDIENTE);
        derivaciones.add(derivacion);
        return derivacion;
    }

    public List<Derivacion> listarDerivaciones(String dniPaciente) {
        return derivaciones.stream()
                .filter(d -> d.dniPaciente().equals(dniPaciente))
                .toList();
    }

    public List<Derivacion> listarTodas() {
        return List.copyOf(derivaciones);
    }

    public Map<String, Long> contarDerivacionesPorEspecialidadDestino() {
        Map<String, Long> conteo = new LinkedHashMap<>();
        for (Derivacion d : derivaciones) {
            conteo.merge(d.especialidadDestino().name(), 1L, Long::sum);
        }
        return conteo;
    }

    private static boolean esVacio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}
