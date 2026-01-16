package com.automationexercise.tests;

import com.automationexercise.models.PaymentData;
import com.automationexercise.models.UserData;
import com.automationexercise.pages.HomePage;
import org.testng.annotations.Test;

public class PlaceOrderTest extends BaseTest {

    @Test
    public void verifyPlaceOrderWithRegistration() {

        // Dinamik email oluştur (Her çalıştığında farklı olsun)
        String uniqueEmail = "test" + System.currentTimeMillis() + "@example.com";

        UserData user = UserData.builder()
                .username("Oto User")
                .email(uniqueEmail) // Dinamik email
                .password("password123")
                .build();

        PaymentData payment = PaymentData.builder()
                .nameOnCard("Test User")
                .cardNumber("4111111111111111")
                .cvc("123")
                .expiryMonth("12")
                .expiryYear("2030")
                .build();

        // YENİ FLOW: Signup -> Create Account -> Continue -> Logged In...
        new HomePage()
                .navigateToUrl("http://automationexercise.com")
                .verifyHomePageVisible()
                .clickSignupLogin()
                .signup(user.getUsername(), user.getEmail()) // Login yerine Signup
                .fillAccountDetailsAndCreate(user)           // Formu doldur
                .verifyAccountCreated()                      // Oluştuğunu doğrula
                .clickContinue()                             // Devam et
                .verifyUserLoggedIn(user.getUsername())      // Artık giriş yapılmış durumda
                .clickProducts()
                .addProductToCart()
                .clickCart()
                .verifyCartPageVisible()
                .clickProceedToCheckout()
                .verifyAddressAndOrderDetails()
                .enterCommentAndPlaceOrder("Otomasyon siparişi")
                .fillPaymentDetailsAndPay(payment)
                .verifyOrderPlacedSuccess()
                .clickDeleteAccount()
                .verifyAccountDeleted()
                .clickContinue();
    }
}