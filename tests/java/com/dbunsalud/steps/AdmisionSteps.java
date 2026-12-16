package com.dbunsalud.steps;

import com.dbunsalud.domain.Admision;
import com.dbunsalud.domain.TipoMiembro;
import com.dbunsalud.service.AdmisionService;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AdmisionSteps {

    private static final LocalDate HOY = LocalDate.of(2026, 6, 15);

    private AdmisionService admisionService;
    private String dniActual;
    private Admision ultimaAdmision;
    private RuntimeException ultimoError;

    @Before
    public void reiniciar() {
        admisionService = new AdmisionService(HOY);
        dniActual = null;
        ultimaAdmision = null;
        ultimoError = null;
    }

    @Given("que el paciente {string} fue admitido con código universitario {string} y tipo de miembro {string}")
    public void queElPacienteFueAdmitido(String dni, String codigoUniversitario, String tipoMiembro) {
        admisionService.registrarAdmision(
                dni,
                "Paciente " + dni,
                codigoUniversitario,
                TipoMiembro.valueOf(tipoMiembro),
                "Enf. Admisión",
                "Consulta inicial");
    }

    @When("registro la admisión del paciente {string} con DNI {string}, código universitario {string}, tipo de miembro {string}, atendido por el enfermero {string} y motivo {string}")
    public void registroLaAdmision(String nombres, String dni, String codigoUniversitario,
                                   String tipoMiembro, String enfermero, String motivo) {
        dniActual = dni;
        try {
            ultimaAdmision = admisionService.registrarAdmision(
                    dni, nombres, codigoUniversitario, TipoMiembro.valueOf(tipoMiembro), enfermero, motivo);
            ultimoError = null;
        } catch (RuntimeException e) {
            ultimoError = e;
        }
    }

    @When("intento registrar la admisión del paciente {string} con DNI {string}, código universitario {string}, tipo de miembro {string}, atendido por el enfermero {string} y motivo {string}")
    public void intentoRegistrarLaAdmision(String nombres, String dni, String codigoUniversitario,
                                           String tipoMiembro, String enfermero, String motivo) {
        dniActual = dni;
        try {
            ultimaAdmision = admisionService.registrarAdmision(
                    dni, nombres, codigoUniversitario, TipoMiembro.valueOf(tipoMiembro), enfermero, motivo);
            ultimoError = null;
        } catch (RuntimeException e) {
            ultimoError = e;
        }
    }

    @Then("la admisión se registra sin errores")
    public void laAdmisionSeRegistraSinErrores() {
        assertNull(ultimoError, "No se esperaba error al admitir: "
                + (ultimoError != null ? ultimoError.getMessage() : ""));
        assertNotNull(ultimaAdmision, "Se esperaba una admisión registrada");
    }

    @Then("se rechaza la admisión con el error {string}")
    public void seRechazaLaAdmisionConElError(String mensaje) {
        assertNotNull(ultimoError, "Se esperaba un error de validación en la admisión");
        assertTrue(ultimoError.getMessage().contains(mensaje),
                "Mensaje de error inesperado: " + ultimoError.getMessage());
    }

    @Then("el paciente {string} debe estar admitido en el servicio médico")
    public void elPacienteDebeEstarAdmitido(String dni) {
        assertTrue(admisionService.estaAdmitido(dni), "Se esperaba admisión activa para " + dni);
    }

    @Then("el paciente {string} no debe estar admitido en el servicio médico")
    public void elPacienteNoDebeEstarAdmitido(String dni) {
        assertFalse(admisionService.estaAdmitido(dni), "No se esperaba admisión activa para " + dni);
    }

    @Then("la admisión debe tener estado {string} y enfermero {string}")
    public void laAdmisionDebeTenerEstadoYEnfermero(String estado, String enfermero) {
        Admision admision = admisionService.consultarAdmision(dniActual);
        assertEquals(Admision.Estado.valueOf(estado), admision.estado(), "Estado inesperado");
        assertEquals(enfermero, admision.enfermero(), "Enfermero inesperado");
    }

    @Then("la admisión debe tener tipo de miembro {string}")
    public void laAdmisionDebeTenerTipoDeMiembro(String tipoMiembro) {
        assertNotNull(ultimaAdmision, "No hay admisión registrada");
        assertEquals(TipoMiembro.valueOf(tipoMiembro), ultimaAdmision.paciente().tipoMiembro(),
                "Tipo de miembro inesperado");
    }
}
