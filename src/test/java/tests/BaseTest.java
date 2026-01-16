package com.automationexercise.tests;

import com.automationexercise.drivers.Driver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    @BeforeMethod
    public void setup() {
        Driver.getDriver(); // Tarayıcıyı ayağa kaldır
    }

    @AfterMethod
    public void tearDown() {
        Driver.quitDriver(); // Test bitince kapat
    }
}