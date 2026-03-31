package com.appname.ui;

import net.serenitybdd.screenplay.targets.Target;

public class EnterInfoUi_01 {
    public static final Target TXT_MAIN_TEXT = Target.the("principal and centerinfo text")
            .locatedBy("//div[@class='login_logo']");

    public static final Target USERNAME = Target.the("user name input")
            .locatedBy("//input[@id='user-name']");

    public static final Target PASS = Target.the("pass input")
            .locatedBy("//input[@id='password']");

    public static final Target BTN_SUBMIT = Target.the("button submit")
            .locatedBy("//input[@id='login-button']");

    public static final Target TXT_LOG_QUESTION = Target.the("info error")
            .locatedBy("//span[@class='title']");
}
