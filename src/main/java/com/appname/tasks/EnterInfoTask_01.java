package com.appname.tasks;

import io.cucumber.datatable.DataTable;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.List;
import java.util.Map;

import static com.appname.ui.EnterInfoUi_01.*;
import static com.appname.ui.EnterInfoUi_01.BTN_SUBMIT;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EnterInfoTask_01 implements Task {

    private DataTable data;

    public EnterInfoTask_01(DataTable data){
        this.data = data;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        List<Map<String,String>> values = data.asMaps(String.class, String.class);

        actor.attemptsTo(
                WaitUntil.the(TXT_MAIN_TEXT, isVisible()).forNoMoreThan(60).seconds(),
                Enter.theValue(values.get(0).get("Username")).into(USERNAME),
                Enter.theValue(values.get(0).get("Pass")).into(PASS),
                Click.on(BTN_SUBMIT)
        );
    }

    public static EnterInfoTask_01 Form(DataTable data){
        return instrumented(EnterInfoTask_01.class,data);
    }
}