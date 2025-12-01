package com.nttdata.mystore.step;

import com.nttdata.mystore.page.MystoreLoginPage;
import org.openqa.selenium.WebDriver;

public class MystoreLoginStep {

    private WebDriver driver;
    private MystoreLoginPage mystoreLoginPage;

    // El constructor ahora simplemente instancia la clase Page.
    // PageFactory.initElements se llama dentro del constructor de MystoreLoginPage.
    public MystoreLoginStep(WebDriver driver) {
        this.driver = driver;
        this.mystoreLoginPage = new MystoreLoginPage(driver);
    }

    public void navegarAMyStore() {
        driver.get("https://qalab.bensg.com/store/pe/");
    }

    public void hacerClicEnIniciarSesion() {
        // Obtiene el elemento y luego hace clic.
        mystoreLoginPage.getSignInLink().click();
    }

    public void ingresarCredenciales(String email, String password) {
        // Obtiene los elementos y luego envía el texto.
        mystoreLoginPage.getEmailInput().sendKeys(email);
        mystoreLoginPage.getPasswordInput().sendKeys(password);
    }

    public void hacerClicEnElBotonDeLogin() {
        mystoreLoginPage.getSubmitLoginButton().click();
    }

    public String obtenerNombreDeUsuario() {
        // Obtiene el elemento y luego su texto.
        return mystoreLoginPage.getAccountUsername().getText();
    }

    public String obtenerMensajeDeError() {
        return mystoreLoginPage.getErrorMessage().getText();
    }
}