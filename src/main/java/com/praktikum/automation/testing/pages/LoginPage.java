package com.praktikum.automation.testing.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {

    private final By loginMenu = By.id("login2");
    private final By username = By.id("loginusername");
    private final By password = By.id("loginpassword");
    private final By loginBtn = By.xpath("//button[text()='Log in']");
    private final By logoutBtn = By.id("logout2");
    private By loginModal = By.id("logInModal");
    private By welcomeUser = By.id("nameofuser");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void openLoginModal() {
        click(loginMenu);
    }

    public void login(String user, String pass) {
        openLoginModal();
        type(username, user);
        type(password, pass);
        click(loginBtn);
    }

    public boolean isLoggedIn() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(loginModal));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeUser))
                    .isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getLoginAlert() {
        return getAlertText();
    }
}