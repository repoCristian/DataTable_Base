package com.appname.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.appname.ui.OrdeValidation_QuestionUI_02.TXT_THANKS_MESSAGE;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class OrderValidation_Question_02 implements Question<Boolean> {
    @Override
    public Boolean answeredBy(Actor actor) {
        WaitUntil.the(TXT_THANKS_MESSAGE, isVisible()).forNoMoreThan(30).seconds();
        return true;
    }

    public static OrderValidation_Question_02 seeMessage(){
        return new OrderValidation_Question_02();
    }
}
