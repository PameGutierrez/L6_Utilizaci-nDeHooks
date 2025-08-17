Feature: Login
  Para verificar que el usuario pueda iniciar sesión correctamente en OrangeHRM Demo

  Background:
    Given el usuario está en la página de login de OrangeHRM

  Scenario: Inicio de sesión válido
    When ingresa "Admin" y "admin123"
    Then se muestra la pantalla principal del Dashboard

  Scenario: Inicio de sesión inválido
    When ingresa "Admin" y "claveIncorrecta"
    Then se muestra un mensaje de error de credenciales inválidas