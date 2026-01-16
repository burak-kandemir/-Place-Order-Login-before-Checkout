package com.automationexercise.pages;

import com.automationexercise.models.UserData;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SignupPage extends BasePage {
    // Locatorlar aynen kalıyor...
    private final By password = By.id("password");
    private final By firstName = By.id("first_name");
    private final By lastName = By.id("last_name");
    private final By address1 = By.id("address1");
    private final By country = By.id("country");
    private final By state = By.id("state");
    private final By city = By.id("city");
    private final By zipcode = By.id("zipcode");
    private final By mobileNumber = By.id("mobile_number");
    private final By createAccountBtn = By.xpath("//button[@data-qa='create-account']");

    public AccountCreatedPage fillAccountDetailsAndCreate(UserData user) {
        // Form doldurma işlemleri (Aynen kalsın)
        sendKeys(password, user.getPassword());
        sendKeys(firstName, user.getUsername());
        sendKeys(lastName, "Test");
        sendKeys(address1, "Test Address 123");
        sendKeys(state, "Test State");
        sendKeys(city, "Test City");
        sendKeys(zipcode, "00000");
        sendKeys(mobileNumber, "1234567890");

        // --- KRİTİK DÜZELTME ---
        // Butona tıkla
        click(createAccountBtn);

        // FREN: Tıkladıktan sonra hemen koşma.
        // URL'in 'account_created' kelimesini içerdiğinden emin olana kadar bekle.
        // Bu satır Eager modunun yarattığı senkronizasyon sorununu %100 çözer.
        try {
            wait.until(ExpectedConditions.urlContains("account_created"));
        } catch (Exception e) {
            // Eğer URL değişmediyse (bazen ilk tık işlemez), tekrar tıkla ve bekle
            click(createAccountBtn);
            wait.until(ExpectedConditions.urlContains("account_created"));
        }
        // -----------------------

        return new AccountCreatedPage();
    }
}