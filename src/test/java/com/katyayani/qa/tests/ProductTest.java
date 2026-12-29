package com.katyayani.qa.tests;

import com.katyayani.qa.pages.ProductDetailsPage;
import com.katyayani.qa.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class ProductTest extends BaseTest {

    @Test(description = "TC-03 The products page lists products")
    public void productsPageListsProducts() {
        Assert.assertFalse(new ProductsPage(driver).open().productNames().isEmpty());
    }

    @Test(description = "TC-04 Searching an exact name finds that product")
    public void searchFindsProduct() {
        List<String> names = new ProductsPage(driver).open().search("Blue Top").productNames();
        Assert.assertTrue(names.contains("Blue Top"), "Found: " + names);
    }

    @Test(description = "TC-05 Searching for nonsense returns no products")
    public void searchWithNoMatchIsEmpty() {
        List<String> names = new ProductsPage(driver).open().search("zzzqa").productNames();
        Assert.assertTrue(names.isEmpty(), "Found: " + names);
    }

    @Test(description = "TC-06 The details page shows the right product")
    public void detailsPageShowsProduct() {
        Assert.assertEquals(new ProductDetailsPage(driver).open(1).name(), "Blue Top");
    }
}
