package com.automationexercise.pages;

import org.openqa.selenium.By;

public class AccountDeletedPage extends BasePage {
    private final By accountDeletedHeader = By.xpath("//b[text()='Account Deleted!']");
    private final By continueBtn = By.xpath("//a[@data-qa='continue-button']");

    public AccountDeletedPage verifyAccountDeleted() {
        verifyElementVisible(accountDeletedHeader);
        return this;
    }

    // Zincir burada bitiyor veya Home'a dönüyor
    public void clickContinue() {
        click(continueBtn);
    }
}