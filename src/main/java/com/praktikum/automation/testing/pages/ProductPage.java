package com.praktikum.automation.testing.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends BasePage {

    private final By firstProduct = By.cssSelector(".card-title a");
    private final By addToCartBtn = By.xpath("//a[text()='Add to cart']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void selectFirstProduct() {
        click(firstProduct);
    }

    public void addToCart() {
        click(addToCartBtn);
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }
}