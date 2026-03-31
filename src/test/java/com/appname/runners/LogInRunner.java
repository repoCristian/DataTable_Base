package com.appname.runners;


import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberSerenityRunner;
import org.junit.runner.RunWith;

@RunWith(CucumberSerenityRunner.class)
@CucumberOptions(
        features = "src/test/resources/features/login.feature",
        glue = "com/appname/stepDefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        tags = "@CorrectCredentials"
)

public class LogInRunner {
}
