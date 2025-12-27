package com.praktikum.automation.testing.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    private final By cartMenu = By.id("cartur");
    private final By cartTableRows = By.cssSelector("#tbodyid tr");
    private final By placeOrderBtn = By.xpath("//button[text()='Place Order']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void openCart() {
        click(cartMenu);
    }

    public void clickPlaceOrder() {
        click(placeOrderBtn);
    }

    public boolean hasProduct() {
        wait.until(ExpectedConditions.presenceOfElementLocated(cartTableRows));
        return driver.findElements(cartTableRows).size() > 0;
    }

    public String getAddToCartAlert() {
        return getAlertText();
    }
}