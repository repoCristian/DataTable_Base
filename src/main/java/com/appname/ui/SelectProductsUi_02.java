package com.appname.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.apache.xmlbeans.impl.xb.xsdschema.Public;

public class SelectProductsUi_02 {

    public static final Target TXT_PRODUCTS = Target.the("message products")
            .locatedBy("//span[@data-test='title']");

    public static final Target BTN_BACKPACK = Target.the("select backpack")
            .locatedBy("//button[@data-test='add-to-cart-sauce-labs-backpack']");

    public static final Target BTN_TSHIRT = Target.the("select t-shirt")
            .locatedBy("//button[@data-test='add-to-cart-sauce-labs-bolt-t-shirt']");

    public static final Target BTN_CART = Target.the("select button next")
            .locatedBy("//a[@data-test='shopping-cart-link']");
}
