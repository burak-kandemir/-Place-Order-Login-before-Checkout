package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {
    private final By homeLogo = By.cssSelector("img[alt='Website for automation practice']");
    private final By signupLoginBtn = By.xpath("//a[contains(text(),'Signup / Login')]");
    private final By productsBtn = By.xpath("//a[@href='/products']");
    private final By loggedInText = By.xpath("//li[contains(.,'Logged in as')]");

    public HomePage navigateToUrl(String url) {
        driver.get(url);
        return this;
    }

    public HomePage verifyHomePageVisible() {
        verifyElementVisible(homeLogo);
        return this;
    }

    public LoginPage clickSignupLogin() {
        click(signupLoginBtn);

        // --- KRİTİK DÜZELTME ---
        // Butona bastıktan sonra hemen gitme, URL'in değiştiğinden emin ol.
        // Bu satır, Eager modunun yarattığı senkronizasyon sorununu çözer.
        try {
            wait.until(ExpectedConditions.urlContains("login"));
        } catch (Exception e) {
            // Eğer URL değişmediyse tekrar tıklamayı dene (Bazen ilk tık işlemiyor)
            click(signupLoginBtn);
            wait.until(ExpectedConditions.urlContains("login"));
        }
        // ------------------------

        return new LoginPage();
    }

    public HomePage verifyUserLoggedIn(String username) {
        verifyTextVisible(loggedInText, username);
        return this;
    }

    public ProductsPage clickProducts() {
        click(productsBtn);
        return new ProductsPage();
    }
}