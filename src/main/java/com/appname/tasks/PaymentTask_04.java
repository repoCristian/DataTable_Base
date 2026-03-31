package com.appname.tasks;

import io.cucumber.datatable.DataTable;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.List;
import java.util.Map;

import static com.appname.ui.PaymentUi_04.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class PaymentTask_04 implements Task {
    private DataTable data;

    public PaymentTask_04(DataTable data){
        this.data = data;
    }


    @Override
    public <T extends Actor> void performAs(T actor) {
        List<Map<String,String>> values = data.asMaps(String.class, String.class);

        actor.attemptsTo(
                WaitUntil.the(TXT_YOURINFORMATION, isVisible()).forNoMoreThan(30).seconds(),
                Enter.theValue(values.get(0).get("Firstname")).into(INP_FIRSTNAME),
                Enter.theValue(values.get(0).get("Lastname")).into(INP_LASTTNAME),
                Enter.theValue(values.get(0).get("ZipCode")).into(INP_POSTALCODE),
                Click.on(BTN_CONTINUE),
                WaitUntil.the(TXT_OVERVIEW, isVisible()).forNoMoreThan(30).seconds(),
                Click.on(BTN_FINISH)
        );
    }

    public static PaymentTask_04 Form(DataTable data){
        return instrumented(PaymentTask_04.class,data);
    }
}
