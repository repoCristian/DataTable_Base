package com.appname.stepDefinitions;

import com.appname.questions.LogInVisibleQuestions_01;
import com.appname.tasks.EnterInfoTask_01;
import com.appname.tasks.GoTo_00;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.*;

public class LoginStepDef {
    @Before
    public void setStage(){
        setTheStage(new OnlineCast());
    }

    @Given("the user open website")
    public void theUserOpenWebsite(){
        theActorCalled("User").wasAbleTo(
                GoTo_00.on()
        );
    }
/*
    @When("the user sign in")
    public void theUserSignIn(DataTable data){
        theActorInTheSpotlight().attemptsTo(
                EnterInfoTask_01.Form(data));
    }

    @Then("the user should see products in the cart")
    public void userShouldSeeProductsInTheCart(){
        theActorInTheSpotlight().should(
                seeThat(LogInVisibleQuestions_01.succesRegister())
        );
    }
*/
}
