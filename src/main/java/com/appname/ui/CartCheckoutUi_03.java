package com.appname.ui;

import net.serenitybdd.screenplay.targets.Target;

public class CartCheckoutUi_03 {

    public static final Target TXT_YOURCART = Target.the("button your cart")
            .locatedBy("//span[@data-test='title']");

    public static final Target BTN_CHECKOUT = Target.the("button checkout")
            .locatedBy("//button[@data-test='checkout']");

}
