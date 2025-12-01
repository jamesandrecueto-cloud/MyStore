package com.nttdata.mystore.stepdefinition;

import com.nttdata.mystore.step.MystoreCreateacountStep;
import com.nttdata.mystore.step.MystoreLoginStep;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class AccountStepDefinition {

    private WebDriver driver;
    private MystoreLoginStep loginStep;
    private MystoreCreateacountStep createAccountStep;

    // Se asume que el driver es inyectado por una clase Hooks
    public AccountStepDefinition(WebDriver driver) {
        this.driver = driver;
        this.loginStep = new MystoreLoginStep(driver);
        this.createAccountStep = new MystoreCreateacountStep(driver);
    }
    @Given("estoy en la página de inicio de MyStore")
    public void estoy_en_la_página_de_inicio_de_my_store() {
        loginStep.navegarAMyStore();
    }

    @And("doy clic en el link del texto {string}")
    public void doyClicEnElLinkDelTexto(String arg0) {
        // Write code here that turns the phrase above into concrete actions
        createAccountStep.hacerClicEnCrearCuenta();
        throw new PendingException();
    }


    @And("lleno el formulario de creación de cuenta con datos válidos")
    public void lleno_el_formulario_de_creación_de_cuenta_con_datos_válidos() {
        createAccountStep.completarInformacionPersonal(
                "Mr.", "Pepe", "Valdivia", "Password123", "10", "5", "1990"
        );
    }

    @And("doy clic en el botón guardar")
    public void doy_clic_en_el_botón_guardar() {
        createAccountStep.hacerClicEnRegistrar();
    }

    @Then("deberia ver mi usuario en la esquina superior derecha")
    public void deberia_ver_mi_usuario_en_la_esquina_superior_derecha(String expectedUsername) {
        String actualUsername = loginStep.obtenerNombreDeUsuario();
        Assert.assertEquals("El nombre de usuario no coincide", expectedUsername, actualUsername);
    }


}