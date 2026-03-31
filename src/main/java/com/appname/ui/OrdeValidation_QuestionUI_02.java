package com.appname.ui;

import net.serenitybdd.screenplay.targets.Target;

public class OrdeValidation_QuestionUI_02 {
    public static final Target TXT_THANKS_MESSAGE = Target.the("thanks message is present")
            .locatedBy("//h2[@data-test='complete-header']");
}
