package com.nttdata.mystore.stepdefinition;

import com.nttdata.mystore.page.MystoreCreateaccountPage;
import com.nttdata.mystore.utilities.website.Website;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class AccountStepDefinition {
    private String generatedEmail;

    @Steps (shared = true)
    Website url;

    @Steps (shared = true)
    MystoreCreateaccountPage accountStepDefinition;


    @Given("estoy en la página de inicio de MyStore")
    public void User_navigates_to_the_website() {
        url.navigateTo("https://qalab.bensg.com/store/pe/");
    }

    @When("doy clic en la opción de iniciar sesión")
    public void User_clicks_on_sign_in_option() {
        accountStepDefinition.clickIniciarSesion();

    }
    @And("doy clic en el link del texto Crea una cuenta aquí")
    public void User_clicks_on_create_account_here_link() {
        accountStepDefinition.clickCrearUnaCuentaAqui();
    }

    @And("lleno el formulario de creación de cuenta con datos válidos")
    public void lleno_el_formulario_de_creación_de_cuenta_con_datos_válidos() {
        generatedEmail = "Andre" + System.currentTimeMillis() + "@test.com";

        accountStepDefinition.seleccionarGenero("Mrs");
        accountStepDefinition.typeNombre("Andre");
        accountStepDefinition.typeApellido("Ricalde");
        accountStepDefinition.typeEmail(generatedEmail);
        accountStepDefinition.typePassword("@kricalde1");
        accountStepDefinition.typeFechaNacimiento("17/08/1997");
        accountStepDefinition.aceptarTodo();

    }

    @And("doy clic en el botón guardar")
    public void click_on_save_button() {
        accountStepDefinition.clickRegistrar();
    }

    @Then("deberia ver mi usuario en la esquina superior derecha")
    public void validate_user_created_successfully() {
        accountStepDefinition.validarNombreUsuario("Andre  Ricalde");
    }
}