package pages;

import base.BasePage;
import org.openqa.selenium.By;

public class ProductPage extends BasePage {

    private By addToCartButton = By.id("add-to-cart-button-4"); // example id for a product page
    private By qty = By.id("product_enteredQuantity_4");

    public void addToCart(int quantity) {
        try {
            // if quantity present set it
            type(qty, String.valueOf(quantity));
        } catch (Exception ignored) {}
        click(addToCartButton);
    }
}
