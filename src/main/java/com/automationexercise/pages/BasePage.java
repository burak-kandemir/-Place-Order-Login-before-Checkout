package com.automationexercise.pages;

import com.automationexercise.drivers.Driver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;

public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage() {
        this.driver = Driver.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    protected void click(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.click();
        } catch (Exception e) {
            // Normal tık çalışmazsa JS Click devreye girer
            System.out.println("JS Click kullanılıyor: " + locator);
            WebElement element = driver.findElement(locator);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
        }
    }

    // --- GÜNCELLENEN METOT ---
    protected void sendKeys(By locator, String text) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

            // Elemente odaklanmak için sayfayı kaydır (Scroll)
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);

            element.clear();
            element.sendKeys(text);
        } catch (TimeoutException e) {
            Assert.fail("Element bulunamadı veya yazı yazılamadı: " + locator);
        }
    }
    // -------------------------

    protected void verifyTextVisible(By locator, String expectedText) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        Assert.assertTrue(element.getText().contains(expectedText),
                "Beklenen metin: " + expectedText + " ama bulunan: " + element.getText());
    }

    protected void verifyElementVisible(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            Assert.assertTrue(element.isDisplayed());
        } catch (Exception e) {
            Assert.fail("Element görünür olmadı: " + locator);
        }
    }
}