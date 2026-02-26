package com.swaglabs.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class DriverFactory {
    private static final Logger log = LoggerFactory.getLogger(DriverFactory.class);
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverFactory() {}

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            log.info("Initializing new ChromeDriver instance");
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--no-sandbox");
            driver.set(new ChromeDriver(options));
            log.debug("ChromeDriver started successfully");
        }
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            log.info("Quitting WebDriver instance");
            driver.get().quit();
            driver.remove();
            log.debug("WebDriver instance quit and removed from ThreadLocal");
        }
    }
}