package com.dbunsalud.steps;

import com.dbunsalud.domain.SenalVencimiento;
import com.dbunsalud.domain.SugerenciaReabastecimiento;
import com.dbunsalud.service.KardexService;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class KardexSteps {

    private static final LocalDate HOY = LocalDate.of(2026, 6, 15);

    private KardexService kardex;
    private List<SenalVencimiento> senales;

    @Before
    public void reiniciar() {
        kardex = new KardexService(HOY);
        senales = List.of();
    }

    @Given("que existe el medicamento {string} con nombre {string}")
    public void queExisteElMedicamento(String codigo, String nombre) {
        kardex.registrarMedicamento(codigo, nombre);
    }

    @Given("que el stock mínimo de {string} es {int} unidades")
    public void queElStockMinimoEs(String codigo, int minimo) {
        kardex.configurarStockMinimo(codigo, minimo);
    }

    @Given("que se registró una entrada de {int} unidades del medicamento {string} en el lote {string} con vencimiento {string}")
    public void queSeRegistroUnaEntrada(int cantidad, String codigo, String lote, String vencimiento) {
        registrarEntrada(cantidad, codigo, lote, LocalDate.parse(vencimiento));
    }

    @When("registro una salida de {int} unidades del medicamento {string} por el motivo {string}")
    public void registroUnaSalida(int cantidad, String codigo, String motivo) {
        kardex.registrarSalida(codigo, cantidad, motivo);
    }

    @When("consulto las señales de vencimiento para los próximos {int} días")
    public void consultoLasSenalesDeVencimiento(int dias) {
        senales = kardex.senalesVencimiento(dias);
    }

    @Then("las señales de vencimiento incluyen el lote {string} con {int} días para vencer y nivel {string}")
    public void lasSenalesIncluyenElLote(String codigoLote, int dias, String nivel) {
        SenalVencimiento senal = senales.stream()
                .filter(s -> s.codigoLote().equals(codigoLote))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Se esperaba el lote " + codigoLote + " en las señales"));
        assertEquals(dias, senal.diasParaVencer(), "Días para vencer inesperados");
        assertEquals(nivel, senal.nivel(), "Nivel de alerta inesperado");
    }

    @Then("las señales de vencimiento no incluyen el lote {string}")
    public void lasSenalesNoIncluyenElLote(String codigoLote) {
        assertTrue(senales.stream().noneMatch(s -> s.codigoLote().equals(codigoLote)),
                "No se esperaba el lote " + codigoLote + " en las señales");
    }

    @Then("el kardex sugiere reabastecer el medicamento {string} por el motivo {string}")
    public void elKardexSugiereReabastecer(String codigo, String motivo) {
        SugerenciaReabastecimiento sugerencia = kardex.sugerenciasReabastecimiento().stream()
                .filter(s -> s.codigoMedicamento().equals(codigo))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Se esperaba sugerencia de reabastecimiento para " + codigo));
        assertEquals(motivo, sugerencia.motivo(), "Motivo de reabastecimiento inesperado");
    }

    @Then("el stock total de {string} debe ser {int}")
    public void elStockTotalDebeSer(String codigo, int esperado) {
        assertEquals(esperado, kardex.consultarStock(codigo),
                "Stock total inesperado para " + codigo);
    }

    @Then("el lote {string} del medicamento {string} debe tener {int} unidades")
    public void elLoteDebeTener(String lote, String codigo, int esperado) {
        assertEquals(esperado, kardex.consultarStockLote(codigo, lote),
                "Stock inesperado en el lote " + lote);
    }

    private void registrarEntrada(int cantidad, String codigo, String lote, LocalDate vencimiento) {
        String nombre = kardex.getNombreMedicamento(codigo);
        String nombreUsado = nombre != null ? nombre : codigo;
        kardex.registrarEntrada(codigo, nombreUsado, lote, vencimiento, cantidad, "Compra a proveedor");
    }
}
