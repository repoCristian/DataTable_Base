package com.appname.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/addProducts.feature",
        glue = "com/appname/stepDefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        tags = "@happyPath"
)

public class AddProductRunner {
}
