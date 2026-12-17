package com.demosite.framework.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static synchronized ExtentReports getReport() {

        if (extent == null) {

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(
                            "reports/AutomationReport.html");

            spark.config().setReportName(
                    "DemoQA Automation Test Report");

            spark.config().setDocumentTitle(
                    "Automation Execution Results");

            extent = new ExtentReports();

            extent.attachReporter(spark);

            extent.setSystemInfo("Application", "DemoQA");
            extent.setSystemInfo("Framework", "Selenium Java");
            extent.setSystemInfo("Design Pattern", "POM");
            extent.setSystemInfo("Testing Tool", "TestNG");
        }

        return extent;
    }
}