package com.automationexercise.pages;

import com.automationexercise.models.PaymentData;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PaymentPage extends BasePage {
    private final By nameCard = By.name("name_on_card");
    private final By cardNum = By.name("card_number");
    private final By cvc = By.name("cvc");
    private final By expiryMonth = By.name("expiry_month");
    private final By expiryYear = By.name("expiry_year");
    private final By payBtn = By.id("submit");

    public OrderSuccessPage fillPaymentDetailsAndPay(PaymentData data) {
        // Kart bilgilerini gir (Artık sayfa yüklendiği için burası hata vermeyecek)
        sendKeys(nameCard, data.getNameOnCard());
        sendKeys(cardNum, data.getCardNumber());
        sendKeys(cvc, data.getCvc());
        sendKeys(expiryMonth, data.getExpiryMonth());
        sendKeys(expiryYear, data.getExpiryYear());

        // Ödeme Yap butonuna tıkla
        click(payBtn);

        // --- FREN MEKANİZMASI (Future Fix) ---
        // Ödemeye bastıktan sonra siparişin alındığını görmeden ilerleme.
        // Bazen 'payment_done' sayfasına geçiş uzun sürebilir.
        try {
            // URL'de "payment_done" görene kadar bekle veya Success mesajını bekle
            wait.until(ExpectedConditions.urlContains("payment_done"));
        } catch (Exception e) {
            // Eğer geçiş olmadıysa (tıklama kaçtıysa) tekrar tıkla
            click(payBtn);
            wait.until(ExpectedConditions.urlContains("payment_done"));
        }
        // -------------------------------------

        return new OrderSuccessPage();
    }
}