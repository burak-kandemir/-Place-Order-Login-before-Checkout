package com.automationexercise.drivers;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.Objects;

public class Driver {
    private static WebDriver driver;

    private Driver() {}

    public static WebDriver getDriver() {
        if (Objects.isNull(driver)) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();

            // --- REKLAM VE PERFORMANS AYARLARI ---
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--disable-gpu");

            // EAGER STRATEJİSİ (HAYAT KURTARICI):
            // Sayfanın tamamen (resimler, reklamlar vs) yüklenmesini beklemez.
            // HTML hazır olduğu an testi başlatır.
            options.setPageLoadStrategy(PageLoadStrategy.EAGER);

            driver = new ChromeDriver(options);

            // Timeout sürelerini bu site için biraz cömert tutuyoruz
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
            driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));
        }
        return driver;
    }

    public static void quitDriver() {
        if (Objects.nonNull(driver)) {
            driver.quit();
            driver = null;
        }
    }
}