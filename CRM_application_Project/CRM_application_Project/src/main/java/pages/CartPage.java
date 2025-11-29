package pages;

import base.BasePage;
import org.openqa.selenium.By;

public class CartPage extends BasePage {
    private By cartLink = By.cssSelector("a[href='/cart']");
    private By termsCheckbox = By.id("termsofservice");
    private By checkoutBtn = By.id("checkout");

    public void gotoCart() {
        click(cartLink);
    }

    public void acceptTermsAndCheckout() {
        click(termsCheckbox);
        click(checkoutBtn);
    }
}
