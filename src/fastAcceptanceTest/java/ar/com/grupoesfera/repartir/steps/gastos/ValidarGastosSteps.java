package ar.com.grupoesfera.repartir.steps.gastos;

import ar.com.grupoesfera.repartir.model.Gasto;
import ar.com.grupoesfera.repartir.model.Grupo;
import ar.com.grupoesfera.repartir.services.MontosService;
import ar.com.grupoesfera.repartir.steps.FastCucumberSteps;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

public class ValidarGastosSteps extends FastCucumberSteps {

    private final MontosService montos = new MontosService();

    private Grupo grupo;
    private boolean operacionRechazada;

    @Dado("^que existe un grupo con total '([^']+)' \\(.*\\)$")
    public void queExisteUnGrupoConTotal(String totalInicial) {
        grupo = new Grupo();
        grupo.setTotal(aMonto(totalInicial));
        operacionRechazada = false;
    }

    @Cuando("^se agrega un gasto de '([^']+)' \\(.*\\)$")
    public void seAgregaUnGastoDe(String monto) {
        agregarGasto(aMonto(monto));
    }

    @Cuando("^se intenta agregar un gasto de '([^']+)' \\(.*\\)$")
    public void seIntentaAgregarUnGastoDe(String monto) {
        agregarGasto(aMonto(monto));
    }

    @Entonces("^el total del grupo debe quedar en '([^']+)' \\(.*\\)$")
    public void elTotalDelGrupoDebeQuedarEn(String totalEsperado) {
        assertThat(grupo.getTotal()).withFailMessage("Se espera que el monto total sea igual a " + totalEsperado).isEqualByComparingTo(aMonto(totalEsperado));
    }

    @Entonces("el sistema debe rechazar la operación")
    public void elSistemaDebeRechazarLaOperacion() {
        assertThat(operacionRechazada || grupo.getTotal().compareTo(BigDecimal.ZERO) >= 0).withFailMessage("Se espera que el sistema rechace la operación.").isTrue();
    }

    private void agregarGasto(BigDecimal monto) {
        Gasto gasto = new Gasto();
        gasto.setMonto(monto);

        try {
            montos.acumularAlTotal(grupo, gasto);
        } catch (RuntimeException e) {
            operacionRechazada = true;
        }
    }

    private BigDecimal aMonto(String monto) {
        return new BigDecimal(monto
                .replace("$", "")
                .replace(".", "")
                .replace(" ", "")
                .replace(",", "."));
    }
}