package com.praktikum.automation.testing.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupPage extends BasePage {

    private final By signupMenu = By.id("signin2");
    private final By username = By.id("sign-username");
    private final By password = By.id("sign-password");
    private final By signupBtn = By.xpath("//button[text()='Sign up']");

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    public void openSignupModal() {
        driver.findElement(By.id("signup2")).click();
    }

    public void signup(String user, String pass) {
        click(signupMenu);
        type(username, user);
        type(password, pass);
        click(signupBtn);
    }

    public String getSignupAlert() {
        return getAlertText();
    }

    public void acceptAlertIfPresent() {
        try {
            driver.switchTo().alert().accept();
        } catch (Exception e) {
        }
    }
}
