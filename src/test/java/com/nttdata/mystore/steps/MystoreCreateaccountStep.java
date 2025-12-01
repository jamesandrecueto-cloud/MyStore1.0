package com.nttdata.mystore.steps;

import com.nttdata.mystore.page.MystoreCreateaccountPage;
import net.thucydides.core.annotations.Step;

public class MystoreCreateaccountStep extends MystoreCreateaccountPage{

    // Serenity inicializa esto automáticamente, no hace falta 'new' ni constructor
    MystoreCreateaccountPage createAccountPage;

    @Step("Navegar a la sección de crear cuenta")
    public void irAFormularioCrearCuenta() {
        createAccountPage.clickIniciarSesion();
        createAccountPage.clickCrearUnaCuentaAqui();
    }

    @Step("Completar el formulario de registro con los datos del usuario")
    public void completarInformacionPersonal(String genero, String nombre, String apellido, String email, String password, String fechaNacimiento) {

        createAccountPage.seleccionarGenero(genero);
        createAccountPage.typeNombre(nombre);
        createAccountPage.typeApellido(apellido);
        createAccountPage.typeEmail(email);
        createAccountPage.typePassword(password);
        createAccountPage.typeFechaNacimiento(fechaNacimiento);
        createAccountPage.aceptarTodo();
    }

    @Step("Clic en registro")
    public void completarRegistro() {
        createAccountPage.clickRegistrar();
    }

    @Step("Validando usuario")
    public void validandoUser (String usuario)   {
        createAccountPage.validarNombreUsuario(usuario );


}


}
