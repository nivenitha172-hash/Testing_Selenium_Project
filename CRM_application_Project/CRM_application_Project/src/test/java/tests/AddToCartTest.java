package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductPage;
import pages.CartPage;
import utils.ScreenshotUtils;

public class AddToCartTest extends BaseTest {

    @Test
    public void searchAndAddToCart() throws InterruptedException {
        HomePage home = new HomePage();
        home.search("14.1-inch Laptop"); // adjust search term as required

        // Normally you would click product link from search results; simplified here:
        ProductPage product = new ProductPage();
        product.addToCart(1);

        // small wait to let cart update
        Thread.sleep(2000);

        CartPage cart = new CartPage();
        cart.gotoCart();

        // Take screenshot of cart
        String path = ScreenshotUtils.takeScreenshot("cart_page");
        Assert.assertNotNull(path, "Screenshot should be taken and path returned.");
    }
}
