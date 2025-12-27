package com.praktikum.automation.testing.test.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtil {

    private static final String SCREENSHOT_DIR =
            "test-output/screenshots/";

    public static String takeScreenshot(WebDriver driver, String testName) {
        if (driver == null) {
            System.err.println("[ScreenshotUtil] Driver is null");
            return null;
        }

        try {
            File src = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File dir = new File(SCREENSHOT_DIR);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String fileName = testName + ".png";
            File dest = new File(dir, fileName);

            FileUtils.copyFile(src, dest);

            return "screenshots/" + fileName;

        } catch (WebDriverException | IOException e) {
            System.err.println("[ScreenshotUtil] Failed to take screenshot");
            e.printStackTrace();
            return null;
        }
    }
}
