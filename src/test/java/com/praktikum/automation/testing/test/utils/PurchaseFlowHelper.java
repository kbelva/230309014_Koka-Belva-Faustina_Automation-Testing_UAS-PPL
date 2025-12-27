package com.praktikum.automation.testing.test.utils;

import com.praktikum.automation.testing.pages.*;
import org.openqa.selenium.WebDriver;

public class PurchaseFlowHelper {

    private final WebDriver driver;

    public PurchaseFlowHelper(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String user, String pass) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(user, pass);
    }

    public void completePurchase() {
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);
        CheckoutPage checkout = new CheckoutPage(driver);

        product.selectFirstProduct();
        product.addToCart();

        cart.openCart();
        cart.clickPlaceOrder();

        checkout.fillForm(
                TestData.CUSTOMER_NAME,
                TestData.COUNTRY,
                TestData.CITY,
                TestData.CREDIT_CARD,
                TestData.MONTH,
                TestData.YEAR
        );

        checkout.confirmPurchase();
        checkout.finish();
    }
}