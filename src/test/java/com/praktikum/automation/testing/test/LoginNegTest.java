package com.praktikum.automation.testing.test;

import com.praktikum.automation.testing.pages.LoginPage;
import com.praktikum.automation.testing.test.utils.BaseTest;
import com.praktikum.automation.testing.test.utils.TestData;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginNegTest extends BaseTest {

    @Test
    public void loginWithInvalidCredential() {
        LoginPage login = new LoginPage(driver);
        login.login(TestData.INVALID_USERNAME, TestData.INVALID_PASSWORD);
        Assert.assertEquals(login.getLoginAlert(), "Wrong password.", "Alert tidak sesuai");
    }
}