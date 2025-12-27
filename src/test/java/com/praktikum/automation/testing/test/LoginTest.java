package com.praktikum.automation.testing.test;

import com.praktikum.automation.testing.pages.LoginPage;
import com.praktikum.automation.testing.test.utils.BaseTest;
import com.praktikum.automation.testing.test.utils.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void loginWithValidCredential() {
        LoginPage login = new LoginPage(driver);
        login.login(TestData.VALID_USERNAME, TestData.VALID_PASSWORD);
        Assert.assertTrue(login.isLoggedIn(), "Login gagal dengan user valid");
    }
}
