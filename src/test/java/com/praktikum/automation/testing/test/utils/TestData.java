package com.praktikum.automation.testing.test.utils;

import java.util.UUID;

public class TestData {

    public static String email;
    public static String password;

    public static void generateUser() {
        email = "user_" + UUID.randomUUID() + "@mail.com";
        password = "Password123!";
    }

    public static final String VALID_USERNAME = "user_for_testing";
    public static final String VALID_PASSWORD = "12345";

    public static final String INVALID_USERNAME = "invalid_user";
    public static final String INVALID_PASSWORD = "wrongpass";

    // purchase
    public static final String CUSTOMER_NAME = "Koka Belva";
    public static final String COUNTRY = "Indonesia";
    public static final String CITY = "Banyumas";
    public static final String CREDIT_CARD = "5511111111111";
    public static final String MONTH = "12";
    public static final String YEAR = "2025";
}
