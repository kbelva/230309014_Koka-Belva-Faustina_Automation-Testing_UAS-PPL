package com.praktikum.automation.testing.test;

import com.praktikum.automation.testing.pages.*;
import com.praktikum.automation.testing.test.utils.BaseTest;
import com.praktikum.automation.testing.test.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import java.time.Duration;

public class PurchaseNegTest extends BaseTest {

    @Test
    public void purchaseWithoutFillingForm() {

        driver.get(ConfigReader.get("baseUrl"));

        ProductPage product = new ProductPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".card-title a"))).click();
        product.addToCart();

        CartPage cart = new CartPage(driver);
        cart.openCart();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()='Place Order']"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("orderModal")));

        CheckoutPage checkout = new CheckoutPage(driver);

        checkout.confirmPurchase();

        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

        checkout.fillName("Test User");
        checkout.fillCreditCard("4111111111111111");

        checkout.confirmPurchase();

        boolean success = checkout.isPurchaseSuccess();

        Assert.assertFalse(
                success,
                "BUG: Checkout berhasil walaupun hanya Name dan Credit Card yang diisi"
        );
    }
}