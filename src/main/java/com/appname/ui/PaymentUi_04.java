package com.appname.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaymentUi_04 {
    public static final Target TXT_YOURINFORMATION = Target.the("message your cart")
            .locatedBy("//span[@data-test='title']");

    public static final Target INP_FIRSTNAME = Target.the("enter first name")
            .locatedBy("//input[@data-test='firstName']");

    public static final Target INP_LASTTNAME = Target.the("enter last name")
            .locatedBy("//input[@data-test='lastName']");

    public static final Target INP_POSTALCODE = Target.the("enter zip code")
            .locatedBy("//input[@data-test='postalCode']");

    public static final Target BTN_CONTINUE = Target.the("button continue")
            .locatedBy("//input[@data-test='continue']");

    public static final Target TXT_OVERVIEW = Target.the("message overview")
            .locatedBy("//span[@data-test='title']");

    public static final Target BTN_FINISH = Target.the("button finish")
            .locatedBy("//button[@data-test='finish']");
}
