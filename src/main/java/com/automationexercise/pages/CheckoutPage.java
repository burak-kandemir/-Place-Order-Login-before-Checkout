package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends BasePage {
    private final By addressDetails = By.id("address_delivery");
    private final By reviewOrder = By.id("cart_info");
    private final By commentArea = By.name("message");
    private final By placeOrderBtn = By.xpath("//a[@href='/payment']");

    public CheckoutPage verifyAddressAndOrderDetails() {
        verifyElementVisible(addressDetails);
        verifyElementVisible(reviewOrder);
        return this;
    }

    public PaymentPage enterCommentAndPlaceOrder(String comment) {
        sendKeys(commentArea, comment);

        // Butona tıkla
        click(placeOrderBtn);

        // --- FREN MEKANİZMASI (Current Error Fix) ---
        // "Place Order"a bastıktan sonra "Payment" sayfasına geçtiğimizden emin ol.
        // Aksi takdirde kod Checkout sayfasında kalıp kart bilgilerini girmeye çalışıyor.
        try {
            wait.until(ExpectedConditions.urlContains("payment"));
        } catch (Exception e) {
            click(placeOrderBtn);
            wait.until(ExpectedConditions.urlContains("payment"));
        }
        // ---------------------------------------------

        return new PaymentPage();
    }
}