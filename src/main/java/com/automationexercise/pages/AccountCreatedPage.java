package com.automationexercise.pages;

import org.openqa.selenium.By;

public class AccountCreatedPage extends BasePage {
    private final By accountCreatedText = By.xpath("//b[contains(text(),'Account Created!')]");
    private final By continueBtn = By.xpath("//a[@data-qa='continue-button']");

    public AccountCreatedPage verifyAccountCreated() {
        verifyElementVisible(accountCreatedText);
        return this;
    }

    public HomePage clickContinue() {
        // ESKİSİ: clickWithJS(continueBtn);
        // YENİSİ:
        click(continueBtn);

        // Reklam atlatma taktiği (Aynen kalsın)
        driver.get("http://automationexercise.com");

        return new HomePage();
    }
}