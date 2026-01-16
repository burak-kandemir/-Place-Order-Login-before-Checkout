package com.automationexercise.models;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UserData {
    private String email;
    private String password;
    private String username;
}