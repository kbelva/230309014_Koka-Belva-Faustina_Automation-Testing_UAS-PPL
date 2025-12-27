package com.praktikum.automation.testing.test;

import com.praktikum.automation.testing.pages.*;
import com.praktikum.automation.testing.test.utils.BaseTest;
import com.praktikum.automation.testing.test.utils.ConfigReader;
import com.praktikum.automation.testing.test.utils.TestData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class PurchaseTest extends BaseTest {

    @Test
    public void purchaseProductSuccessfully() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        TestData.generateUser();

        driver.get(ConfigReader.get("baseUrl"));

        WebElement firstProduct = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".card-title a")));
        firstProduct.click();

        ProductPage product = new ProductPage(driver);
        product.addToCart();

        CartPage cart = new CartPage(driver);
        cart.openCart();

        WebElement placeOrderBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Place Order']")));
        placeOrderBtn.click();

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.fillForm(
                TestData.CUSTOMER_NAME,
                TestData.COUNTRY,
                TestData.CITY,
                TestData.CREDIT_CARD,
                TestData.MONTH,
                TestData.YEAR
        );

        checkout.confirmPurchase();

        Assert.assertTrue(checkout.isPurchaseSuccess());
        checkout.finish();
    }
}