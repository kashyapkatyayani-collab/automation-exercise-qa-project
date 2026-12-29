package com.katyayani.qa.tests;

import com.katyayani.qa.pages.CartPage;
import com.katyayani.qa.pages.ProductDetailsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    private static final int BLUE_TOP = 1;
    private static final int BLUE_TOP_PRICE = 500;

    @Test(description = "TC-07 The cart keeps the chosen quantity and works out the total")
    public void cartCalculatesTotal() {
        CartPage cart = new ProductDetailsPage(driver).open(BLUE_TOP).addToCart(3);
        Assert.assertEquals(cart.firstItemName(), "Blue Top");
        Assert.assertEquals(cart.firstItemQuantity(), 3);
        Assert.assertEquals(cart.firstItemTotal(), 3 * BLUE_TOP_PRICE);
    }

    @Test(description = "TC-08 Removing the only item empties the cart")
    public void removingItemEmptiesCart() {
        CartPage cart = new ProductDetailsPage(driver).open(BLUE_TOP).addToCart(1);
        cart.deleteFirstItem();
        Assert.assertTrue(cart.emptyMessage().contains("Cart is empty"));
    }

    @Test(groups = "known-defect", description = "TC-15 / BUG-01 The cart must never have a negative quantity")
    public void negativeQuantityIsNotAccepted() {
        new ProductDetailsPage(driver).open(BLUE_TOP).addToCart(-5);
        CartPage cart = new CartPage(driver).open();
        if (cart.itemCount() > 0) {
            Assert.assertTrue(cart.firstItemQuantity() > 0,
                    "Cart accepted quantity " + cart.firstItemQuantity()
                            + " with total Rs. " + cart.firstItemTotal());
        }
    }
}
