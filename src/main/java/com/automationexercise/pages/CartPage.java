package com.automationexercise.pages;

import org.openqa.selenium.By;

public class CartPage extends BasePage {
    private final By cartBreadcrumb = By.xpath("//li[text()='Shopping Cart']");
    private final By proceedToCheckoutBtn = By.xpath("//a[text()='Proceed To Checkout']");

    public CartPage verifyCartPageVisible() {
        verifyElementVisible(cartBreadcrumb);
        return this;
    }

    public CheckoutPage clickProceedToCheckout() {
        click(proceedToCheckoutBtn);
        return new CheckoutPage();
    }
}