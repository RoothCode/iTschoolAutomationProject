package com.swaglabs.tests;

import com.swaglabs.pages.InventoryPage;
import com.swaglabs.pages.LoginPage;
import com.swaglabs.utils.Constants;
import org.openqa.selenium.By;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InventoryTests extends com.swaglabs.tests.BaseTest {

    private static final Logger log = LoggerFactory.getLogger(InventoryTests.class);
    private InventoryPage inventory;

    @BeforeMethod
    public void loginAndGoToInventory() {
        log.info("Precondition: Autentification with standard user & navigation to inventory");
        new LoginPage(driver).login(Constants.USERNAME_STANDARD, Constants.PASSWORD);
        inventory = new InventoryPage(driver);
        log.debug("Autentify accepted → InventoryPage initialized");
    }

    @Test(description = "There are 6 products on inventory page")
    public void productsCountTest() {
        log.info("Verify if are exactly 6 products on page inventory ");
        int count = inventory.getProductCount();
        Assert.assertEquals(count, 6, "Number of products must be 6");
        log.info("Test productsCountTest → PASSED (găsite {} produse)", count);
    }

    @Test(description = "Add backpack increases cart badge to 1")
    public void addToCartUpdatesBadgeTest() {
        log.info("Test: adding product → verify if badge become 1");
        inventory.addBackpackToCart();
        String badgeText = inventory.getCartBadgeText();
        Assert.assertEquals(badgeText, "1", "Badge must bee 1 after adding");
        log.info("Test addToCartUpdatesBadgeTest → PASSED (badge = {})", badgeText);
    }

    @Test(description = "Sort low to high shows cheapest first")
    public void sortLowToHighTest() {
        log.info("Test: sorting ascend price → first product must cost $7.99");
        inventory.sortPriceLowToHigh();

        String firstPrice = driver.findElements(By.className("inventory_item_price"))
                .get(0)
                .getText()
                .trim();

        Assert.assertEquals(firstPrice, "$7.99", "First product after sort must be most cheaper");
        log.info("Test sortLowToHighTest → PASSED (primul preț = {})", firstPrice);
    }

    @Test(description = "Remove backpack clears cart badge")
    public void removeFromCartClearsBadgeTest() {
        log.info("Test: ad → eliminate → badge-ul must dissapear (0)");
        inventory.addBackpackToCart();
        log.debug("Product added, badge must be 1");

        String afterAdd = inventory.getCartBadgeText();
        log.debug("Badge after adding: {}", afterAdd);

        inventory.removeBackpackFromCart();
        log.debug("Produs eliminat");

        String afterRemove = inventory.getCartBadgeText();
        Assert.assertEquals(afterRemove, "0", "Badge must be 0 after elimination");
        log.info("Test removeFromCartClearsBadgeTest → PASSED (badge final = {})", afterRemove);
    }
}