package com.nttdata.mystore.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MystoreLoginPage {

    private WebDriver driver;

    // Constructor para inicializar el driver y los elementos de la página
    public MystoreLoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Localizador para el enlace "Iniciar sesión" en la cabecera
    @FindBy(className = "hidden-sm-down")
    private WebElement signInLink;

    // Localizador para el campo de correo electrónico
    @FindBy(id = "field-email")
    private WebElement emailInput;

    // Localizador para el campo de contraseña
    @FindBy(id = "field-password")
    private WebElement passwordInput;

    // Localizador para el botón "Iniciar sesión" del formulario
    @FindBy(id = "submit-login")
    private WebElement submitLoginButton;

    // Localizador para el nombre de usuario en la cabecera (después de iniciar sesión)
    @FindBy(css = "a.account span")
    private WebElement accountUsername;

    // Localizador para el contenedor del mensaje de error
    @FindBy(className = "alert alert-danger")
    private WebElement errorMessage;

    // --- Getters para acceder a los WebElements desde la clase Step ---

    public WebElement getSignInLink() {
        return signInLink;
    }

    public WebElement getEmailInput() {
        return emailInput;
    }

    public WebElement getPasswordInput() {
        return passwordInput;
    }

    public WebElement getSubmitLoginButton() {
        return submitLoginButton;
    }

    public WebElement getAccountUsername() {
        return accountUsername;
    }

    public WebElement getErrorMessage() {
        return errorMessage;
    }
}