package com.nttdata.mystore.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MystoreCreateacountPage {

    private WebDriver driver;

    public MystoreCreateacountPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // --- Sección Inicial: Crear una cuenta ---
    @FindBy(className = "hidden-sm-down")
    private WebElement iniciarSesionLink;

    @FindBy(css = "#content > div > a")
    private WebElement submitCreateButton;

    // --- Formulario de Creación de Cuenta ---

    // Información Personal
    @FindBy(id = "field-id_gender-1")
    private WebElement mrRadioButton;

    @FindBy(id = "field-id_gender-2")
    private WebElement mrsRadioButton;

    @FindBy(id = "field-firstname")
    private WebElement firstNameInput;

    @FindBy(id = "field-lastname")
    private WebElement lastNameInput;

    @FindBy(id = "field-email")
    private WebElement emailInput;

    @FindBy(id = "field-password")
    private WebElement passwordInput;

    @FindBy(id = "field-birthday")
    private WebElement fechaNacimientoInput;

    @FindBy(name = "optin")
    private WebElement ofertasCheckbox;

    @FindBy(name = "psgdpr")
    private WebElement terminosCheckbox;

   @FindBy(name = "customer_privacy")
   private WebElement privacidadCheckbox;

    // Botón de registro
    @FindBy(id = "submitAccount")
    private WebElement registerButton;

    // --- Getters para acceder a los elementos ---

    public WebElement getIniciarSesionLink() {
        return iniciarSesionLink;
    }

    public WebElement getSubmitCreateButton() {
        return submitCreateButton;
    }

    public WebElement getMrRadioButton() {
        return mrRadioButton;
    }

    public WebElement getMrsRadioButton() {
        return mrsRadioButton;
    }

    public WebElement getFirstNameInput() {
        return firstNameInput;
    }

    public WebElement getLastNameInput() {
        return lastNameInput;
    }

    public WebElement getEmailInput(){
        return emailInput;
    }

    public WebElement getPasswordInput() {
        return passwordInput;
    }

    public WebElement getFechaNacimientoInput(String s) {
        return fechaNacimientoInput;
    }
    public WebElement getOfertasCheckbox() {
        return ofertasCheckbox;
    }
    public WebElement getTerminosCheckbox() {
        return terminosCheckbox;
    }
    public WebElement getPrivacidadCheckbox() {
        return privacidadCheckbox;
    }

    public WebElement getRegisterButton() {
        return registerButton;
    }
}