package com.swaglabs.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {

    @FindBy(id = "first-name") private WebElement firstName;
    @FindBy(id = "last-name") private WebElement lastName;
    @FindBy(id = "postal-code") private WebElement zipCode;
    @FindBy(id = "continue") private WebElement continueBtn;
    @FindBy(id = "finish") private WebElement finishBtn;
    @FindBy(className = "complete-header") private WebElement thankYouHeader;
    @FindBy(css = "[data-test='error']") private WebElement errorMsg;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fillInformation(String fname, String lname, String zip) {
        log.info("Filling checkout information: {} {} {}", fname, lname, zip);
        firstName.sendKeys(fname);
        lastName.sendKeys(lname);
        zipCode.sendKeys(zip);
        continueBtn.click();
    }

    public void clickContinueWithoutData() {
        log.info("Attempting continue without filling information");
        continueBtn.click();
    }

    public void completeOrder() {
        log.info("Completing order");
        finishBtn.click();
    }

    public String getSuccessMessage() {
        String msg = thankYouHeader.getText();
        log.debug("Success message: {}", msg);
        return msg;
    }

    public String getErrorMessage() {
        String msg = errorMsg.getText();
        log.debug("Checkout error message: {}", msg);
        return msg;
    }
}