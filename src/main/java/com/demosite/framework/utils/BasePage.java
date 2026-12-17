package com.demosite.framework.utils;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.demosite.framework.config.ConfigReader;

import com.demosite.framework.core.DriverFactory;

public class BasePage {
	@BeforeClass
    @Parameters({"capabilitiesFile"})
    public void setup(@Optional("chrome_latest_sl.json") String capabilitiesFile) {
        DriverFactory.initDriver(capabilitiesFile);
    }
	public static void loginApplication()
	{
		 WebDriver driver = DriverFactory.getDriver();
		    String url = ConfigReader.get("demoqa.url");
	        driver.get("url");
	}

}
