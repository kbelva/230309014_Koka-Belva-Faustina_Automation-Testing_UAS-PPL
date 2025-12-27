package com.praktikum.automation.testing.test;

import com.praktikum.automation.testing.pages.SignupPage;
import com.praktikum.automation.testing.test.utils.BaseTest;
import com.praktikum.automation.testing.test.utils.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SignupTest extends BaseTest {

    @Test
    public void signupNewUserSuccessfully() {
        TestData.generateUser();

        SignupPage signup = new SignupPage(driver);
        signup.signup(TestData.email, TestData.password);

        String alertText = signup.getSignupAlert();

        Assert.assertTrue(
                alertText.toLowerCase().contains("sign up successful")
                        || alertText.toLowerCase().contains("this user already exist"),
                "Signup response tidak sesuai"
        );
    }
}