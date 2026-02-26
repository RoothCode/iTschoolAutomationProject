package com.swaglabs.tests;

import com.swaglabs.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {
    protected WebDriver driver;
    protected final Logger log = LoggerFactory.getLogger(getClass());

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        log.info("===== Starting test setup =====");
        driver = DriverFactory.getDriver();
        driver.get("https://www.saucedemo.com/");
        log.debug("Navigated to base URL: https://www.saucedemo.com/");
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        log.info("===== Cleaning up after test =====");
        DriverFactory.quitDriver();
    }
}