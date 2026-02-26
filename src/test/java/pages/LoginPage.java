package com.swaglabs.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends com.swaglabs.pages.BasePage {

    @FindBy(id = "user-name") private WebElement usernameField;
    @FindBy(id = "password") private WebElement passwordField;
    @FindBy(id = "login-button") private WebElement loginButton;
    @FindBy(css = "[data-test='error']") private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        log.info("Attempting login with username: {}", username);
        wait.until(ExpectedConditions.visibilityOf(usernameField)).clear();
        usernameField.sendKeys(username);
        log.debug("Entered username: {}", username);

        passwordField.clear();
        passwordField.sendKeys(password);
        log.debug("Entered password");

        loginButton.click();
        log.info("Clicked login button");
    }

    public String getErrorMessageText() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMessage));
            String msg = errorMessage.getText().trim();
            log.debug("Error message displayed: {}", msg);
            return msg;
        } catch (Exception e) {
            log.warn("No error message element found or not visible");
            return "";
        }
    }

    public boolean isOnInventoryPage() {
        boolean result = wait.until(ExpectedConditions.urlContains("inventory.html"));
        log.debug("Checked if on inventory page: {}", result);
        return result;
    }
}