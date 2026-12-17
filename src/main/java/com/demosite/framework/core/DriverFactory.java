package com.demosite.framework.core;

import com.demosite.framework.config.CapabilityLoader;
import com.fasterxml.jackson.databind.JsonNode;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;

import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;
import java.time.Duration;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> TL = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return TL.get();
    }

    public static void initDriver(String capabilityFile) {
        JsonNode root = CapabilityLoader.load(capabilityFile);
        String env = root.path("environment").path("envType").asText("local");
        String browser = root.path("environment").path("browser").asText("chrome").toLowerCase();

        if (env.equalsIgnoreCase("remote")) {
            initRemote(root, browser);
        } else {
            initLocal(root, browser);
        }
    }

    // ---------------- LOCAL --------------------
    private static void initLocal(JsonNode root, String browser) {

        switch (browser) {

            case "chrome": {
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();

                addLocalArguments(root, options);
                addLocalExperimentalOptions(root, options);

                TL.set(new ChromeDriver(options));
                break;
            }

            case "firefox": {
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions options = new FirefoxOptions();

                addLocalArguments(root, options); // for Firefox addArguments also works

                TL.set(new FirefoxDriver(options));
                break;
            }

            case "edge": {
                WebDriverManager.edgedriver().setup();
                EdgeOptions options = new EdgeOptions();

                addLocalArguments(root, options);

                TL.set(new EdgeDriver(options));
                break;
            }

            case "safari": {
                SafariOptions options = new SafariOptions();
                TL.set(new SafariDriver(options));
                break;
            }

            default:
                throw new RuntimeException("Browser not supported: " + browser);
        }

        WebDriver driver = TL.get();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
    }

    // ------------ REMOTE (SauceLabs / Grid) ----------------
    private static void initRemote(JsonNode root, String browser) {
        try {

            MutableCapabilities options;

            switch (browser) {
                case "firefox":
                    options = new FirefoxOptions();
                    break;
                case "edge":
                    options = new EdgeOptions();
                    break;
                case "safari":
                    options = new SafariOptions();
                    break;
                default:
                    options = new ChromeOptions();
                    break;
            }

            // map capabilities from JSON
            JsonNode caps = root.path("capabilities");
            if (caps.isObject()) {
                caps.fields().forEachRemaining(e ->
                    options.setCapability(e.getKey(), e.getValue().asText())
                );
            }

            // sauce:options
            MutableCapabilities sauceCaps = new MutableCapabilities();
            JsonNode sauceNode = root.path("sauceoptions");
            if (sauceNode.isObject()) {
                sauceNode.fields().forEachRemaining(e ->
                    sauceCaps.setCapability(e.getKey(), e.getValue().asText())
                );
            }

            options.setCapability("sauce:options", sauceCaps);

            String username = System.getenv().getOrDefault("SAUCE_USERNAME", sauceNode.path("username").asText(""));
            String accessKey = System.getenv().getOrDefault("SAUCE_ACCESS_KEY", sauceNode.path("accessKey").asText(""));
            String server = sauceNode.path("server").asText("ondemand.saucelabs.com");

            String remoteUrl =
                    "https://" + username + ":" + accessKey + "@" + server + "/wd/hub";

            RemoteWebDriver driver = new RemoteWebDriver(new URL(remoteUrl), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            TL.set(driver);

        } catch (Exception e) {
            throw new RuntimeException("Remote driver initialization failed", e);
        }
    }


    // ---------------- Utility to add args -------------------

    private static void addLocalArguments(JsonNode root, Object optionsObj) {
        JsonNode args = root.path("environment").path("arguments");
        if (args.isArray()) {
            for (JsonNode a : args) {
                if (optionsObj instanceof ChromeOptions)
                    ((ChromeOptions) optionsObj).addArguments(a.asText());
                else if (optionsObj instanceof FirefoxOptions)
                    ((FirefoxOptions) optionsObj).addArguments(a.asText());
                else if (optionsObj instanceof EdgeOptions)
                    ((EdgeOptions) optionsObj).addArguments(a.asText());
            }
        }
    }

    private static void addLocalExperimentalOptions(JsonNode root, ChromeOptions options) {
        JsonNode exp = root.path("environment").path("experimentalOptions");
        if (exp.isObject()) {
            exp.fields().forEachRemaining(e -> {
                if (e.getValue().isBoolean())
                    options.setExperimentalOption(e.getKey(), e.getValue().asBoolean());
                else
                    options.setExperimentalOption(e.getKey(), e.getValue().asText());
            });
        }
    }

    // --------------- QUIT --------------------
    public static void quitDriver() {
        WebDriver d = TL.get();
        if (d != null) {
            try { d.quit(); } finally { TL.remove(); }
        }
    }
}
