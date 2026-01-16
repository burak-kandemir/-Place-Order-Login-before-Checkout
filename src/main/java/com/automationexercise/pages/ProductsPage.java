package com.automationexercise.pages;

import org.openqa.selenium.By;

public class ProductsPage extends BasePage {
    private final By firstProductAddToCart = By.xpath("(//a[contains(@class,'add-to-cart')])[1]");
    private final By continueShoppingBtn = By.xpath("//button[text()='Continue Shopping']");
    private final By cartBtn = By.xpath("//a[contains(text(),'Cart')]");

    public ProductsPage addProductToCart() {
        click(firstProductAddToCart);
        click(continueShoppingBtn); // Modal'ı kapatmak için
        return this;
    }

    public CartPage clickCart() {
        click(cartBtn);
        return new CartPage();
    }
}