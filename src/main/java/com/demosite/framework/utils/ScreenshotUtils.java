package com.demosite.framework.utils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;
public class ScreenshotUtils {

    public static String captureScreenshot(
            WebDriver driver, String testName)
            throws IOException {

        String timestamp = new SimpleDateFormat(
                "yyyyMMdd_HHmmss_SSS").format(new Date());

        File source = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        File destination = new File(
                "reports/screenshots/" +
                        testName + "_" + timestamp + ".png");

        Files.createDirectories(
                destination.getParentFile().toPath());

        Files.copy(
                source.toPath(),
                destination.toPath());

        return destination.getAbsolutePath();
    }
}