package com.praktikum.automation.testing.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage extends BasePage {

    private final By nameInput = By.id("name");
    private final By countryInput = By.id("country");
    private final By cityInput = By.id("city");
    private final By creditCardInput = By.id("card");
    private final By monthInput = By.id("month");
    private final By yearInput = By.id("year");

    private final By purchaseBtn = By.xpath("//button[text()='Purchase']");
    private final By okBtn = By.xpath("//button[text()='OK']");
    private final By orderModal = By.id("orderModal");
    private final By successPopup = By.className("sweet-alert");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fillName(String name) {
        type(nameInput, name);
    }

    public void fillCreditCard(String cc) {
        type(creditCardInput, cc);
    }

    public void fillForm(String name, String country, String city,
                         String card, String month, String year) {
        type(this.nameInput, name);
        type(this.countryInput, country);
        type(this.cityInput, city);
        type(this.creditCardInput, card);
        type(this.monthInput, month);
        type(this.yearInput, year);
    }

    public void confirmPurchase() {
        click(purchaseBtn);
    }

    public boolean isModalDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(orderModal)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isPurchaseSuccess() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("sweet-alert"))).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void finish() {
        click(okBtn);
    }
}