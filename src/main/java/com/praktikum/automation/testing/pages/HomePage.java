package com.praktikum.automation.testing.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private final By productMenu = By.id("menu-product");
    private final By logoutBtn = By.id("logout2");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void goToProductPage() {
        click(productMenu);
    }

    public boolean isUserLoggedIn() {
        return isDisplayed(logoutBtn);
    }

    public boolean isLoggedOut() {
        return !isDisplayed(logoutBtn);
    }

    public void logout() {
        click(logoutBtn);
    }
}