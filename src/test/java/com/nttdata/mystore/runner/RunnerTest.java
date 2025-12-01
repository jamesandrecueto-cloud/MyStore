package com.nttdata.mystore.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features", // Ruta donde están mis archivos .feature
    glue = "com.nttdata.mystore.stepdefinitions", // Paquete donde están mis step definitions
    plugin = {"pretty", "html:target/cucumber-reports.html"}, // Reportes
    monochrome = true // Salida legible en consola
)
public class RunnerTest {
}