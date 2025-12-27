package com.praktikum.automation.testing.test.report;

import com.aventstack.extentreports.*;
import com.praktikum.automation.testing.test.utils.BaseTest;
import com.praktikum.automation.testing.test.utils.DriverFactory;
import com.praktikum.automation.testing.test.utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.testng.*;

public class TestListener implements ITestListener {

    private static ExtentReports report = ExtentManager.getReport();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest t = report.createTest(result.getMethod().getMethodName());

        if (result.getTestClass().getName().toLowerCase().contains("neg")) {
            t.assignCategory("Negative Test");
        } else {
            t.assignCategory("Positive Test");
        }

        test.set(t);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest extentTest = test.get();
        extentTest.fail(result.getThrowable());

        WebDriver driver = ((BaseTest) result.getInstance()).getDriver();

        if (driver == null) {
            extentTest.warning("Driver NULL, screenshot skipped");
            return;
        }

        String path = ScreenshotUtil.takeScreenshot(
                driver,
                result.getMethod().getMethodName() + "_FAIL"
        );

        if (path != null) {
            try {
                extentTest.addScreenCaptureFromPath(path);
            } catch (Exception e) {
                extentTest.warning(e.getMessage());
            }
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        report.flush();
    }
}