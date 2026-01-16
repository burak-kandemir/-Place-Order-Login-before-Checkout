package com.automationexercise.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {
    // Mevcut Login locatorları...
    private final By emailInput = By.xpath("//input[@data-qa='login-email']");
    private final By passwordInput = By.xpath("//input[@data-qa='login-password']");
    private final By loginBtn = By.xpath("//button[@data-qa='login-button']");

    // Yeni Signup locatorları
    private final By signupNameInput = By.xpath("//input[@data-qa='signup-name']");
    private final By signupEmailInput = By.xpath("//input[@data-qa='signup-email']");
    private final By signupBtn = By.xpath("//button[@data-qa='signup-button']");

    public HomePage login(String email, String password) {
        sendKeys(emailInput, email);
        sendKeys(passwordInput, password);
        click(loginBtn);
        return new HomePage();
    }

    // Yeni Metot: Kayıt ol butonuna tıklar ve Signup sayfasına gider
    public SignupPage signup(String name, String email) {
        sendKeys(signupNameInput, name);
        sendKeys(signupEmailInput, email);
        click(signupBtn);
        return new SignupPage();
    }
}