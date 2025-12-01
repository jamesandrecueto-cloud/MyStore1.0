package com.nttdata.mystore.runner;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features", // Ruta donde están mis archivos
    glue = "com.nttdata.mystore.stepdefinition", // Paquete donde están mis step definitions
    tags = "@CreateAccount", // Etiqueta para filtrar qué escenarios correr
    plugin = {"pretty", "html:target/cucumber-reports.html"}, // Reportes
    monochrome = true // Salida legible en consola
)
public class RunnerTest {
}