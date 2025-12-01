@LoginMyStore
Feature: Login MyStore
  Background:
    Given estoy en la página de inicio de MyStore
    When doy clic en la opción de iniciar sesión

    @LoginExitoso
    Scenario: Iniciar sesión con credenciales validas
        And ingreso un correo electrónico y una contraseña válidos
        And hago clic en el botón de iniciar sesión
        Then debería ver mi usuario en la esquina superior derecha

    @LoginFallido
    Scenario: Iniciar sesión con credenciales inválidas
        And ingreso un correo electrónico o una contraseña inválidos
        And hago clic en el botón de iniciar sesión
        Then debería ver un mensaje de error indicando que las credenciales son incorrectas
