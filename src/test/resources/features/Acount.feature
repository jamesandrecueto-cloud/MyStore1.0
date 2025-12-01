@CreateAccount
Feature: Crear cuenta en MyStore
  Background:
    Given estoy en la página de inicio de MyStore
    When doy clic en la opción de iniciar sesión

Scenario: Crear una cuenta en MyStore
And doy clic en el link del texto Crea una cuenta aquí
And lleno el formulario de creación de cuenta con datos válidos
And doy clic en el botón guardar
Then deberia ver mi usuario en la esquina superior derecha