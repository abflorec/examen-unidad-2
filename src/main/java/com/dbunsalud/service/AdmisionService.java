package com.dbunsalud.service;

import com.dbunsalud.domain.Admision;
import com.dbunsalud.domain.PacienteUniversitario;
import com.dbunsalud.domain.TipoMiembro;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AdmisionService {

    private final LocalDate fechaReferencia;
    private final Map<String, PacienteUniversitario> pacientes = new LinkedHashMap<>();
    private final Map<String, Admision> admisionesActivas = new LinkedHashMap<>();
    private final List<Admision> historialAdmisiones = new ArrayList<>();
    private int contador = 0;

    public AdmisionService(LocalDate fechaReferencia) {
        if (fechaReferencia == null) {
            throw new IllegalArgumentException("La fecha de referencia es obligatoria");
        }
        this.fechaReferencia = fechaReferencia;
    }

    public Admision registrarAdmision(String dni, String nombres, String codigoUniversitario,
                                      TipoMiembro tipoMiembro, String enfermero, String motivoConsulta) {
        if (dni == null || !dni.matches("\\d{8}")) {
            throw new ValidacionAdmisionException("DNI inválido: debe tener 8 dígitos");
        }
        if (esVacio(nombres)) {
            throw new ValidacionAdmisionException("El nombre del paciente es obligatorio");
        }
        if (esVacio(codigoUniversitario)) {
            throw new ValidacionAdmisionException(
                    "El código universitario es obligatorio para admitir a una persona de la universidad");
        }
        if (tipoMiembro == null) {
            throw new ValidacionAdmisionException("El tipo de miembro universitario es obligatorio");
        }
        if (esVacio(enfermero)) {
            throw new ValidacionAdmisionException("El enfermero de admisión es obligatorio");
        }
        if (esVacio(motivoConsulta)) {
            throw new ValidacionAdmisionException("El motivo de consulta es obligatorio");
        }
        if (admisionesActivas.containsKey(dni)) {
            throw new ValidacionAdmisionException("El paciente ya tiene una admisión activa en DBUN-Salud");
        }

        PacienteUniversitario paciente = new PacienteUniversitario(
                dni, nombres, codigoUniversitario, tipoMiembro);
        pacientes.put(dni, paciente);

        contador++;
        String id = String.format("ADM-%03d", contador);
        Admision admision = new Admision(
                id, paciente, fechaReferencia, enfermero, motivoConsulta, Admision.Estado.ADMITIDO);
        admisionesActivas.put(dni, admision);
        historialAdmisiones.add(admision);
        return admision;
    }

    public boolean estaAdmitido(String dni) {
        return dni != null && admisionesActivas.containsKey(dni);
    }

    public Admision consultarAdmision(String dni) {
        Admision admision = admisionesActivas.get(dni);
        if (admision == null) {
            throw new ValidacionAdmisionException("No existe una admisión activa para el DNI " + dni);
        }
        return admision;
    }

    public List<Admision> listarAdmisiones() {
        return List.copyOf(historialAdmisiones);
    }

    public LocalDate getFechaReferencia() {
        return fechaReferencia;
    }

    private static boolean esVacio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}
