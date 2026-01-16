package com.automationexercise.pages;

import org.openqa.selenium.By;

public class OrderSuccessPage extends BasePage {
    // ESKİSİ (Hatalı): By.xpath("//p[contains(text(),'Your order has been placed successfully!')]");
    // Sitedeki metin farklı olduğu için bu patlıyordu.

    // YENİSİ (Garantili):
    // Metin değişse bile "data-qa" özelliği değişmez. Bu başlık "ORDER PLACED!" yazan yerdir.
    private final By successMessage = By.cssSelector("[data-qa='order-placed']");

    private final By deleteAccountBtn = By.xpath("//a[@href='/delete_account']");

    public OrderSuccessPage verifyOrderPlacedSuccess() {
        // Artık metni değil, başarının kendisini doğruluyoruz
        verifyElementVisible(successMessage);
        return this;
    }

    public AccountDeletedPage clickDeleteAccount() {
        click(deleteAccountBtn);
        return new AccountDeletedPage();
    }
}