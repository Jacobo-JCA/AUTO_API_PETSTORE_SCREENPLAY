package com.miejemplo.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(features = "src/test/resources/features/consulta.feature", glue = "com.miejemplo.stepdefinitions", snippets = CucumberOptions.SnippetType.CAMELCASE)
public class UserRunner {
}
