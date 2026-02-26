package com.swaglabs.pages;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class InventoryPage extends BasePage {

    @FindBy(css = "[data-test='add-to-cart-sauce-labs-backpack']") private WebElement addBackpack;
    @FindBy(css = "[data-test='remove-sauce-labs-backpack']") private WebElement removeBackpack;
    @FindBy(className = "product_sort_container") private WebElement sortSelect;
    @FindBy(className = "shopping_cart_link") private WebElement cartLink;
    @FindBy(className = "shopping_cart_badge") private WebElement cartBadge;
    @FindBy(className = "inventory_item") private java.util.List<WebElement> products;

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public int getProductCount() {
        int count = products.size();
        log.debug("Found {} products on inventory page", count);
        return count;
    }

    public void addBackpackToCart() {
        log.info("Adding Sauce Labs Backpack to cart");
        wait.until(ExpectedConditions.elementToBeClickable(addBackpack)).click();
        log.debug("Clicked add to cart for backpack");
    }

    public void removeBackpackFromCart() {
        log.info("Removing Sauce Labs Backpack from cart");
        wait.until(ExpectedConditions.elementToBeClickable(removeBackpack)).click();
        log.debug("Clicked remove from cart for backpack");
    }

    public void sortPriceLowToHigh() {
        log.info("Sorting products by price low to high");
        new Select(sortSelect).selectByValue("lohi");
        try { Thread.sleep(300); } catch (InterruptedException ignored) {}
        log.debug("Sort applied");
    }

    public void goToCart() {
        log.info("Navigating to cart");
        cartLink.click();
    }

    public String getCartBadgeText() {
        try {
            String text = cartBadge.getText();
            log.debug("Cart badge shows: {}", text);
            return text;
        } catch (NoSuchElementException e) {
            log.debug("No cart badge visible (cart is empty)");
            return "0";
        }
    }
}