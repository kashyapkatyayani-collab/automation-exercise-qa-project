package com.katyayani.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage {

    private static final By NAME = By.cssSelector(".product-information h2");
    private static final By QUANTITY = By.id("quantity");
    private static final By ADD_TO_CART = By.cssSelector("button.cart");
    private static final By VIEW_CART = By.cssSelector("#cartModal a[href='/view_cart']");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public ProductDetailsPage open(int productId) {
        driver.get(BASE_URL + "/product_details/" + productId);
        visible(NAME);
        return this;
    }

    public String name() {
        return visible(NAME).getText();
    }

    public CartPage addToCart(int quantity) {
        type(QUANTITY, String.valueOf(quantity));
        click(ADD_TO_CART);
        click(VIEW_CART);
        return new CartPage(driver);
    }
}
