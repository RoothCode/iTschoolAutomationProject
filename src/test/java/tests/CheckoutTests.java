package com.swaglabs.tests;

import com.swaglabs.pages.CartPage;
import com.swaglabs.pages.CheckoutPage;
import com.swaglabs.pages.InventoryPage;
import com.swaglabs.pages.LoginPage;
import com.swaglabs.utils.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTests extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(CheckoutTests.class);

    private void loginAddGoToCheckout() {
        log.debug("Autentificare + adăugare produs + navigare la checkout");
        new LoginPage(driver).login(Constants.USERNAME_STANDARD, Constants.PASSWORD);
        new InventoryPage(driver).addBackpackToCart();
        new InventoryPage(driver).goToCart();
        new CartPage(driver).proceedToCheckout();
    }

    @Test(description = "Successful checkout with valid data")
    public void successfulCheckoutTest() {
        log.info("Test: checkout complet cu date valide → mesaj de succes");

        loginAddGoToCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);
        log.debug("Completare informații: John Doe, 12345");
        checkout.fillInformation("John", "Doe", "12345");

        checkout.completeOrder();

        String successMsg = checkout.getSuccessMessage();
        Assert.assertEquals(successMsg, "Thank you for your order!", "Mesajul de succes nu este cel așteptat");
        log.info("Test successfulCheckoutTest → PASSED (mesaj: '{}')", successMsg);
    }

    @Test(description = "Checkout without first name shows error")
    public void missingFirstNameShowsErrorTest() {
        log.info("Test: checkout fără nume → eroare 'First Name is required'");

        loginAddGoToCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);
        log.debug("Apăsăm Continue fără a completa câmpurile");
        checkout.clickContinueWithoutData();

        String error = checkout.getErrorMessage();
        boolean hasError = error.contains("First Name is required");

        Assert.assertTrue(hasError, "Trebuie să apară eroare pentru lipsa numelui");
        log.info("Test missingFirstNameShowsErrorTest → PASSED (eroare conține 'First Name is required')");
    }
}