package com.praktikum.automation.testing.test.report;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getReport() {
        if (extent == null) {
            ExtentSparkReporter spark =
                    new ExtentSparkReporter("test-output/extent-report.html");

            spark.config().setReportName("Automation Test Report");
            spark.config().setDocumentTitle("Test Result");

            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
        return extent;
    }
}