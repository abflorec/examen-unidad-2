package com.dbunsalud.steps;

import com.dbunsalud.domain.Derivacion;
import com.dbunsalud.domain.Especialidad;
import com.dbunsalud.domain.PrioridadDerivacion;
import com.dbunsalud.domain.TipoMiembro;
import com.dbunsalud.service.AdmisionService;
import com.dbunsalud.service.DerivacionService;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DerivacionSteps {

    private static final LocalDate HOY = LocalDate.of(2026, 6, 15);

    private AdmisionService admisionService;
    private DerivacionService derivacionService;
    private String dniActual;
    private RuntimeException ultimoError;

    @Before
    public void reiniciar() {
        admisionService = new AdmisionService(HOY);
        derivacionService = new DerivacionService(admisionService, HOY);
        dniActual = null;
        ultimoError = null;
    }

    @Given("que el paciente {string} fue admitido en el servicio médico de DBUN-Salud")
    public void queElPacienteFueAdmitidoEnDbunSalud(String dni) {
        admisionService.registrarAdmision(
                dni, "Paciente " + dni, "COD-" + dni,
                TipoMiembro.ESTUDIANTE, "Enf. Admisión", "Consulta inicial");
    }

    @When("el médico {string} de la especialidad {string} deriva al paciente {string} a la especialidad {string} con prioridad {string} y motivo {string}")
    public void elMedicoDerivaAlPaciente(String medico, String origen, String dni, String destino,
                                         String prioridad, String motivo) {
        registrarDerivacion(medico, origen, dni, destino, prioridad, motivo);
    }

    @When("intento que el médico {string} de la especialidad {string} derive al paciente {string} a la especialidad {string} con prioridad {string} y motivo {string}")
    public void intentoQueElMedicoDeriveAlPaciente(String medico, String origen, String dni, String destino,
                                                   String prioridad, String motivo) {
        registrarDerivacion(medico, origen, dni, destino, prioridad, motivo);
    }

    @Then("la derivación se registra sin errores")
    public void laDerivacionSeRegistraSinErrores() {
        assertNull(ultimoError, "No se esperaba error al derivar: "
                + (ultimoError != null ? ultimoError.getMessage() : ""));
    }

    @Then("se rechaza la derivación con el error {string}")
    public void seRechazaLaDerivacionConElError(String mensaje) {
        assertNotNull(ultimoError, "Se esperaba un error de validación en la derivación");
        assertTrue(ultimoError.getMessage().contains(mensaje),
                "Mensaje de error inesperado: " + ultimoError.getMessage());
    }

    @Then("el paciente {string} debe tener una derivación registrada")
    public void elPacienteDebeTenerUnaDerivacion(String dni) {
        assertEquals(1, derivacionService.listarDerivaciones(dni).size(),
                "Número de derivaciones inesperado para " + dni);
    }

    @Then("el paciente {string} no debe tener derivaciones registradas")
    public void elPacienteNoDebeTenerDerivaciones(String dni) {
        assertTrue(derivacionService.listarDerivaciones(dni).isEmpty(),
                "No se esperaban derivaciones para " + dni);
    }

    @Then("la última derivación debe estar en estado {string} con especialidad destino {string} y prioridad {string}")
    public void laUltimaDerivacionDebeEstarEnEstado(String estado, String destino, String prioridad) {
        Derivacion derivacion = ultimaDerivacion();
        assertEquals(Derivacion.Estado.valueOf(estado), derivacion.estado(), "Estado inesperado");
        assertEquals(Especialidad.valueOf(destino), derivacion.especialidadDestino(), "Especialidad destino inesperada");
        assertEquals(PrioridadDerivacion.valueOf(prioridad), derivacion.prioridad(), "Prioridad inesperada");
    }

    @Then("la derivación debe indicar al médico {string} y motivo {string}")
    public void laDerivacionDebeIndicarAlMedicoYMotivo(String medico, String motivo) {
        Derivacion derivacion = ultimaDerivacion();
        assertEquals(medico, derivacion.medicoOrigen(), "Médico que deriva inesperado");
        assertEquals(motivo, derivacion.motivo(), "Motivo de derivación inesperado");
    }

    private void registrarDerivacion(String medico, String origen, String dni, String destino,
                                     String prioridad, String motivo) {
        dniActual = dni;
        try {
            derivacionService.registrarDerivacion(
                    dni, medico, Especialidad.valueOf(origen), Especialidad.valueOf(destino),
                    motivo, PrioridadDerivacion.valueOf(prioridad));
            ultimoError = null;
        } catch (RuntimeException e) {
            ultimoError = e;
        }
    }

    private Derivacion ultimaDerivacion() {
        List<Derivacion> derivaciones = derivacionService.listarDerivaciones(dniActual);
        assertTrue(!derivaciones.isEmpty(), "No hay derivaciones registradas para " + dniActual);
        return derivaciones.get(derivaciones.size() - 1);
    }
}
