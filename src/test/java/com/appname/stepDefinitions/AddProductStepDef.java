package com.appname.stepDefinitions;


import com.appname.questions.OrderValidation_Question_02;
import com.appname.tasks.CartCheckoutTask_03;
import com.appname.tasks.EnterInfoTask_01;
import com.appname.tasks.PaymentTask_04;
import com.appname.tasks.SelectProductsTask_02;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.setTheStage;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class AddProductStepDef {
/*
    @Before
    public void setStage(){setTheStage(new OnlineCast());}
*/
    @When("the user sign in")
    public void theUserSignIn(DataTable data){
        theActorInTheSpotlight().wasAbleTo(
                EnterInfoTask_01.Form(data)
        );
    }

    @And("the user adds products to checkout")
    public void theUserAddsProductsToCheckout(){
        theActorInTheSpotlight().wasAbleTo(
                SelectProductsTask_02.on()
        );


    }

    @And("the user make payment")
    public void theUserMakePayment(DataTable data){
        theActorInTheSpotlight().wasAbleTo(
                PaymentTask_04.Form(data)
        );

    }

    @Then("the user should see thanks message")
    public void theUserShouldSeeThanksMessage(){
            theActorInTheSpotlight().should(
                    seeThat(OrderValidation_Question_02.seeMessage())
            );
    }

}
