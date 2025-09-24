package com.eaab.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.annotations.Steps;
import static org.junit.Assert.assertTrue;

public class LoginEaabSteps extends PageObject {

    @Steps
    private LoginActions loginActions;

    @Given("estoy en la pagina de login del portal")
    public void estoy_en_la_pagina_de_login_del_portal() {
        getDriver().get("https://qa-sgdea.acueducto.com.co/");
    }

    @When("ingreso el usuario {string} y la contrasena {string}")
    public void ingreso_el_usuario_y_la_contrasena(String usuario, String contrasena) {
        loginActions.login(usuario, contrasena);
    }

    @When("hago clic en el boton de iniciar sesion")
    public void hago_clic_en_el_boton_de_iniciar_sesion() {
        loginActions.clickLoginButton();
    }

    @Then("la autenticacion es exitosa")
    public void la_autenticacion_es_exitosa() throws InterruptedException {
        //assertTrue(getDriver().getTitle().contains("SGDEA"));
        loginActions.autenticacionExitosa();
    }
}
