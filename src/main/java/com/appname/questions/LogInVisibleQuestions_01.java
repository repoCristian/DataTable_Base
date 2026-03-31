package com.appname.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.waits.WaitUntil;


import static com.appname.ui.EnterInfoUi_01.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LogInVisibleQuestions_01 implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        WaitUntil.the(TXT_LOG_QUESTION, isVisible()).forNoMoreThan(60).seconds();
        return true;
    }


    public static LogInVisibleQuestions_01 succesRegister(){
        return new LogInVisibleQuestions_01();
    }
}
