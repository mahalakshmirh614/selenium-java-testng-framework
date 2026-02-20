package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.*;

public class AmazonE2ETest extends BaseTest {

    @Test
    public void amazonEndToEndFlow() {

        HomePage home = new HomePage(driver);
        home.searchProduct("iPhone");

        SearchResultsPage results = new SearchResultsPage(driver);
        results.clickFirstProduct();

        ProductPage product = new ProductPage(driver);
        product.addToCart();

        CartPage cart = new CartPage(driver);
        cart.getCartCount();
    }
}