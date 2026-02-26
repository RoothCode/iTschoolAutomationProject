package com.swaglabs.tests;

import com.swaglabs.pages.LoginPage;
import com.swaglabs.utils.Constants;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends com.swaglabs.tests.BaseTest {

    @Test(description = "Valid login redirects to inventory")
    public void validLoginTest() {
        log.info("Starting validLoginTest");
        LoginPage login = new LoginPage(driver);
        login.login(Constants.USERNAME_STANDARD, Constants.PASSWORD);
        boolean redirected = login.isOnInventoryPage();
        Assert.assertTrue(redirected, "Should redirect to inventory page after valid login");
        log.info("validLoginTest → {}", redirected ? "PASSED" : "FAILED");
    }

    @Test(description = "Invalid username shows error")
    public void invalidUsernameTest() {
        log.info("Starting invalidUsernameTest");
        LoginPage login = new LoginPage(driver);
        login.login(Constants.INVALID_USER, Constants.PASSWORD);
        String error = login.getErrorMessageText();
        boolean hasError = error.contains("do not match");
        Assert.assertTrue(hasError, "Error should mention credentials mismatch");
        log.info("invalidUsernameTest → {}", hasError ? "PASSED" : "FAILED");
    }

    @Test(description = "Locked out user shows specific error")
    public void lockedOutUserTest() {
        log.info("Starting lockedOutUserTest");
        LoginPage login = new LoginPage(driver);
        login.login(Constants.USERNAME_LOCKED, Constants.PASSWORD);
        String error = login.getErrorMessageText();
        boolean isLocked = error.contains("locked out");
        Assert.assertTrue(isLocked, "Should show 'locked out' message for locked user");
        log.info("lockedOutUserTest → {}", isLocked ? "PASSED" : "FAILED");
    }
}