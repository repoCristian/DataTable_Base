package com.appname.tasks;

import io.cucumber.datatable.DataTable;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.List;
import java.util.Map;

import static com.appname.ui.CartCheckoutUi_03.BTN_CHECKOUT;
import static com.appname.ui.CartCheckoutUi_03.TXT_YOURCART;
import static com.appname.ui.SelectProductsUi_02.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SelectProductsTask_02 implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                //WaitUntil.the(TXT_PRODUCTS, isPresent()).forNoMoreThan(30).seconds(),
                Click.on(BTN_BACKPACK),
                Click.on(BTN_TSHIRT),
                Click.on(BTN_CART),
                WaitUntil.the(TXT_YOURCART, isVisible()).forNoMoreThan(30).seconds(),
                Click.on(BTN_CHECKOUT)
        );
    }

    public static SelectProductsTask_02 on(){
        return instrumented(SelectProductsTask_02.class);
    }
}
