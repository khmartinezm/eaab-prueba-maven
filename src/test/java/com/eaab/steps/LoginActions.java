package com.eaab.steps;

import net.serenitybdd.core.steps.UIInteractionSteps;
import org.openqa.selenium.By;

import java.time.Duration;

public class LoginActions extends UIInteractionSteps {

    // Selectores de los elementos de la pagina
    private By inputUsuario = By.cssSelector("[placeholder='Ingrese su email']");
    private By inputContrasena = By.cssSelector("[placeholder='Ingrese su contraseña']");
    private By botonLogin = By.xpath("//button[div]");
    private By menuLateral = By.cssSelector("div.layout-sidebar");

    public void login(String usuario, String contrasena) {

        // Usa `withTimeoutOf()` para esperar hasta que el elemento esté presente y visible
        find(inputUsuario).withTimeoutOf(Duration.ofSeconds(10)).waitUntilVisible().type(usuario);
        find(inputContrasena).withTimeoutOf(Duration.ofSeconds(10)).waitUntilVisible().type(contrasena);
        //$(inputUsuario).sendKeys(usuario);
        //$(inputContrasena).sendKeys(contrasena);


    }

    public void clickLoginButton() {
        $(botonLogin).click();
    }

    public void autenticacionExitosa() throws InterruptedException {
        Thread.sleep(5000);
        boolean isVisible = find(menuLateral).isVisible();
    }
}