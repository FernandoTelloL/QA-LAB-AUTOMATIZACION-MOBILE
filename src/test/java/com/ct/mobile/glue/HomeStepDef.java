package com.ct.mobile.glue;

import com.ct.mobile.step.HomeStep;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

public class HomeStepDef {
    private HomeStep homeStep;

    public HomeStepDef() {
        this.homeStep = new HomeStep();
    }

    @Given("estoy en la aplicación de SauceLabs")
    public void estoyEnLaAplicacionDeSauceLabs() {
        homeStep.verificarAplicacionCargada();
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        homeStep.validarProductosCargados();
    }

    @When("agrego {int} del siguiente producto {string}")
    public void agregoUnidadesDelSiguienteProducto(int unidades, String producto) {
        homeStep.agregarProductoAlCarrito(producto, unidades);
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente() {
        homeStep.validarCarritoActualizado();
    }
}
