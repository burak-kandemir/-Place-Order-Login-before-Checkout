package com.automationexercise.models;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class PaymentData {
    private String nameOnCard;
    private String cardNumber;
    private String cvc;
    private String expiryMonth;
    private String expiryYear;
}