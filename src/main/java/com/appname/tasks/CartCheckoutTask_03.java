package com.appname.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.appname.ui.CartCheckoutUi_03.BTN_CHECKOUT;
import static com.appname.ui.CartCheckoutUi_03.TXT_YOURCART;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CartCheckoutTask_03 implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(TXT_YOURCART, isVisible()).forNoMoreThan(30).seconds(),
                Click.on(BTN_CHECKOUT)
        );
    }

    public static CartCheckoutTask_03 on(){
        return instrumented(CartCheckoutTask_03.class);
    }
}
