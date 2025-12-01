package com.nttdata.mystore.page;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

public class MystoreCreateaccountPage extends PageObject {

    // Botón para ir al login (donde está el link de crear cuenta)
    @FindBy(css = "div.user-info a")
    private WebElementFacade iniciarSesionLink;

    // Link o botón que lleva al formulario de registro
    @FindBy(xpath = "//*[@id='content']/div/a")
    private WebElementFacade crearCuentaLink;

    // --- Formulario de Registro ---

    @FindBy(xpath = "//*[@id='field-id_gender-1']")
    private WebElementFacade mrRadioButton;

    @FindBy(xpath = "//*[@id='field-id_gender-2']")
    private WebElementFacade mrsRadioButton;

    @FindBy(id = "field-firstname")
    private WebElementFacade firstNameInput;

    @FindBy(id = "field-lastname")
    private WebElementFacade lastNameInput;

    @FindBy(id = "field-email")
    private WebElementFacade emailInput;

    @FindBy(id = "field-password")
    private WebElementFacade passwordInput;

    @FindBy(id = "field-birthday")
    private WebElementFacade fechaNacimientoInput;

    // Checkboxes
    @FindBy(name = "optin")
    private WebElementFacade ofertasCheckbox;

    @FindBy(name = "psgdpr")
    private WebElementFacade terminosCheckbox;

    @FindBy(name = "customer_privacy")
    private WebElementFacade privacidadCheckbox;

    // Botón final para guardar el registro
    @FindBy(css = "button[data-link-action='save-customer']")   // 🔧 CAMBIADO
    private WebElementFacade registerButton;

    @FindBy(css = "a.account span.hidden-sm-down")
    private WebElementFacade userAccountName;

    // --- MÉTODOS (ACCIONES) ---

    public void clickIniciarSesion() {
        iniciarSesionLink.waitUntilClickable().click();
    }

    public void clickCrearUnaCuentaAqui() {
        crearCuentaLink.waitUntilClickable().click();
    }

    public void seleccionarGenero(String genero) {
        // Comprobamos que realmente estamos en la página de registro
        System.out.println("URL actual: " + getDriver().getCurrentUrl());

        // Por si acaso, espera a que cargue el formulario
        withTimeoutOf(Duration.ofSeconds(20)).waitFor("#customer-form");

        // Elegimos el id según el género
        String idGenero;
        if ("Mrs".equalsIgnoreCase(genero)
                || "Sra".equalsIgnoreCase(genero)
                || "Sra.".equalsIgnoreCase(genero)) {
            idGenero = "field-id_gender-1";   // Sra.
        } else {
            idGenero = "field-id_gender-2";   // Sr.
        }

        System.out.println("Intentando hacer click en radio con id: " + idGenero);

        // IMPORTANTE: NO usamos el WebElementFacade del @FindBy aquí
        WebElement radio = getDriver().findElement(By.id(idGenero));

        // Forzamos el click con JavaScript
        ((JavascriptExecutor) getDriver())
                .executeScript("arguments[0].click();", radio);
    }


    public void typeNombre(String nombre) {
        firstNameInput.waitUntilVisible().type(nombre);
    }

    public void typeApellido(String apellido) {
        lastNameInput.waitUntilVisible().type(apellido);
    }

    public void typeEmail(String email) {
        emailInput.waitUntilVisible().type(email);
    }

    public void typePassword(String password) {
        passwordInput.waitUntilVisible().type(password);
    }

    public void typeFechaNacimiento(String fecha) {
        fechaNacimientoInput.waitUntilVisible().type(fecha);
    }

    public void aceptarTodo() {

        clickCheckboxPorName("optin");             // Recibir ofertas
        clickCheckboxPorName("psgdpr");            // Acepto términos y política
        clickCheckboxPorName("newsletter");        // Suscribirse al boletín
        clickCheckboxPorName("customer_privacy");  // Privacidad de los datos
    }

    private void clickCheckboxPorName(String name) {
        try {
            WebElement cb = getDriver().findElement(By.name(name));
            if (!cb.isSelected()) {
                ((JavascriptExecutor) getDriver())
                        .executeScript("arguments[0].click();", cb);
            }
        } catch (Exception e) {
            System.out.println("No se pudo clickear el checkbox con name=" + name + " -> " + e.getMessage());
        }
    }


    public void clickRegistrar() {
        registerButton.waitUntilClickable().click();
    }

    // Ajusta el @FindBy:


    public void validarNombreUsuario(String expectedUsername) {
        // Espera hasta 10 segundos a que aparezca el nombre en el header
        withTimeoutOf(Duration.ofSeconds(20)).waitFor(userAccountName);

        String actualUsername = userAccountName.getText().trim();
        System.out.println("Nombre mostrado en header: " + actualUsername);

        if (!actualUsername.equals(expectedUsername)) {
            throw new AssertionError("El nombre de usuario no coincide. Esperado: "
                    + expectedUsername + ", Actual: " + actualUsername);
        }
    }

}
