package com.nttdata.mystore.stepdefinition;

import com.nttdata.mystore.step.MystoreLoginStep;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class LoginStepDefinition {

    private MystoreLoginStep loginStep;
    private WebDriver driver;

    public LoginStepDefinition() {


        loginStep = new MystoreLoginStep(driver);
    }


    @Given("estoy en la página de inicio de MyStore")
    public void estoyEnLaPaginaDeInicioDeMyStore() {
        loginStep.navegarAMyStore();
    }

    @When("doy clic en la opción de iniciar sesión")
    public void doyClicEnLaOpcionDeIniciarSesion() {
        loginStep.hacerClicEnIniciarSesion();
    }

    @And("ingreso el correo electrónico {string} y la contraseña {string}")
    public void ingresoElCorreoElectronicoYLaContrasena(String email, String password) {
        loginStep.ingresarCredenciales(email, password);
    }

    @And("hago clic en el botón de iniciar sesión")
    public void hagoClicEnElBotonDeIniciarSesion() {
        loginStep.hacerClicEnElBotonDeLogin();
    }

    @Then("debería ver mi usuario {string} en la página de mi cuenta")
    public void deberiaVerMiUsuarioEnLaPaginaDeMiCuenta(String expectedUsername) {
        String actualUsername = loginStep.obtenerNombreDeUsuario();
        Assert.assertEquals("El nombre de usuario no coincide", expectedUsername, actualUsername);
    }

    @Then("debería ver un mensaje de error que dice {string}")
    public void deberiaVerUnMensajeDeErrorQueDice(String expectedErrorMessage) {
        String actualErrorMessage = loginStep.obtenerMensajeDeError();
        Assert.assertTrue("El mensaje de error no contiene el texto esperado.", actualErrorMessage.contains(expectedErrorMessage));
    }
}