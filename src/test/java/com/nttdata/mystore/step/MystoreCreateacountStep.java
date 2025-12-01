package com.nttdata.mystore.step;

import com.nttdata.mystore.page.MystoreCreateacountPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class MystoreCreateacountStep {

    private WebDriver driver;
    private MystoreCreateacountPage createAccountPage;

    public MystoreCreateacountStep(WebDriver driver) {
        this.driver = driver;
        this.createAccountPage = new MystoreCreateacountPage(driver);
    }

    /**
     * Ingresa el correo electrónico en el campo para crear una nueva cuenta.
     * @param email El correo electrónico a registrar.
     */

    /**
     * Hace clic en el botón "Create an account".
     */
    public void hacerClicEnCrearCuenta() {
        createAccountPage.getSubmitCreateButton().click();
    }

    /**
     * Completa el formulario de información personal.
     * @param title "Mr." o "Mrs."
     * @param firstName Nombre del cliente.
     * @param lastName Apellido del cliente.
     * @param password Contraseña para la cuenta.
     * @param day Día de nacimiento.
     * @param month Mes de nacimiento.
     * @param year Año de nacimiento.
     */
    public void completarInformacionPersonal(String title, String firstName, String lastName, String password, String day, String month, String year) {
        if ("Mr.".equalsIgnoreCase(title)) {
            createAccountPage.getMrRadioButton().click();
        } else {
            createAccountPage.getMrsRadioButton().click();
        }
        createAccountPage.getFirstNameInput().sendKeys(firstName);
        createAccountPage.getLastNameInput().sendKeys(lastName);
        createAccountPage.getEmailInput().sendKeys("jamesandrehoyosmeza@gmail.com"); // El email ya está prellenado
        createAccountPage.getPasswordInput().sendKeys(password);
        createAccountPage.getFechaNacimientoInput("28/04/1989");// Seleccionar fecha de nacimiento
        createAccountPage.getOfertasCheckbox().click();
        createAccountPage.getPrivacidadCheckbox().click();
        createAccountPage.getTerminosCheckbox().click();
    }
    public void hacerClicEnRegistrar() {
        createAccountPage.getRegisterButton().click();
    }


}


