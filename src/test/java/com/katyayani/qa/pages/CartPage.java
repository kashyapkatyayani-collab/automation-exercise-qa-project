package com.katyayani.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    private static final By ROWS = By.cssSelector("#cart_info_table tbody tr");
    private static final By NAME = By.cssSelector(".cart_description h4");
    private static final By QUANTITY = By.cssSelector(".cart_quantity button");
    private static final By TOTAL = By.cssSelector(".cart_total_price");
    private static final By DELETE = By.cssSelector(".cart_quantity_delete");
    private static final By EMPTY = By.id("empty_cart");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage open() {
        driver.get(BASE_URL + "/view_cart");
        return this;
    }

    public String firstItemName() {
        return visible(NAME).getText();
    }

    public int firstItemQuantity() {
        return Integer.parseInt(visible(QUANTITY).getText().trim());
    }

    /** Reads "Rs. 1500" as 1500. */
    public int firstItemTotal() {
        return Integer.parseInt(visible(TOTAL).getText().replace("Rs.", "").trim());
    }

    public int itemCount() {
        return driver.findElements(ROWS).size();
    }

    public CartPage deleteFirstItem() {
        click(DELETE);
        wait.until(ExpectedConditions.visibilityOfElementLocated(EMPTY));
        return this;
    }

    public String emptyMessage() {
        return visible(EMPTY).getText();
    }
}
