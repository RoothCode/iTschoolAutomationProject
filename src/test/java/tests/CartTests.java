package com.swaglabs.tests;

import com.swaglabs.pages.CartPage;
import com.swaglabs.pages.InventoryPage;
import com.swaglabs.pages.LoginPage;
import com.swaglabs.utils.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTests extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(CartTests.class);

    @Test(description = "Added product is visible in cart")
    public void itemAppearsInCartTest() {
        log.info("Test: autentificare → adăugare produs → verificare în coș");

        log.debug("Autentificare cu user standard");
        new LoginPage(driver).login(Constants.USERNAME_STANDARD, Constants.PASSWORD);

        InventoryPage inventory = new InventoryPage(driver);
        log.debug("Adăugare Sauce Labs Backpack în coș");
        inventory.addBackpackToCart();
        inventory.goToCart();

        CartPage cart = new CartPage(driver);
        int itemCount = cart.getCartItemCount();

        Assert.assertEquals(itemCount, 1, "Ar trebui să existe exact 1 produs în coș");
        log.info("Test itemAppearsInCartTest → PASSED (produse în coș: {})", itemCount);
    }
}