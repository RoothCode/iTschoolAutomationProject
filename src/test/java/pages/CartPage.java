package com.swaglabs.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends com.swaglabs.pages.BasePage {

    @FindBy(id = "checkout") private WebElement checkoutBtn;
    @FindBy(className = "inventory_item_name") private java.util.List<WebElement> cartItemNames;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void proceedToCheckout() {
        log.info("Proceeding to checkout");
        checkoutBtn.click();
    }

    public int getCartItemCount() {
        int count = cartItemNames.size();
        log.debug("Found {} items in cart", count);
        return count;
    }
}