package com.katyayani.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class ProductsPage extends BasePage {

    private static final By HEADING = By.cssSelector(".features_items h2.title");
    private static final By SEARCH_BOX = By.id("search_product");
    private static final By SEARCH_BUTTON = By.id("submit_search");
    private static final By PRODUCT_NAMES =
            By.cssSelector(".features_items .productinfo p");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public ProductsPage open() {
        driver.get(BASE_URL + "/products");
        visible(HEADING);
        return this;
    }

    public ProductsPage search(String text) {
        type(SEARCH_BOX, text);
        click(SEARCH_BUTTON);
        wait.until(ExpectedConditions.textToBePresentInElementLocated(HEADING, "SEARCHED PRODUCTS"));
        return this;
    }

    public List<String> productNames() {
        return driver.findElements(PRODUCT_NAMES).stream()
                .map(e -> e.getDomProperty("textContent").trim())
                .toList();
    }
}
