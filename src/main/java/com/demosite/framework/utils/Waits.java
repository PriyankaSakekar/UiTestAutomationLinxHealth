package com.demosite.framework.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class Waits {

    private WebDriver driver;

    public Waits(WebDriver driver, int seconds) {
        this.driver = driver;
    }

    public void clickWhenReady(By locator, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        wait.ignoring(StaleElementReferenceException.class)
            .ignoring(ElementClickInterceptedException.class)
            .until(ExpectedConditions.elementToBeClickable(locator))
            .click();
    }

    public void clickWhenReady(WebElement element, int timeoutSeconds) {
        new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
            .ignoring(StaleElementReferenceException.class)
            .ignoring(ElementClickInterceptedException.class)
            .until(ExpectedConditions.elementToBeClickable(element))
            .click();
    }

    public void safeClick(By locator, int timeoutSeconds) {
        int attempts = 0;
        while (attempts < 3) {
            try {
                WebElement ele = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                        .until(ExpectedConditions.elementToBeClickable(locator));
                ele.click();
                return;
            } catch (Exception e) {
                attempts++;
            }
        }
        throw new RuntimeException("Could not click locator: " + locator);
    }
}
