# src/test/resources/features/login.feature
Feature: Autenticacion de usuario

  Scenario: Inicio de sesion exitoso
    Given estoy en la pagina de login del portal
    When ingreso el usuario "dchalar" y la contrasena "Acueducto2025*"
    And hago clic en el boton de iniciar sesion
    Then la autenticacion es exitosa
    And selecciona un rol del desplegable