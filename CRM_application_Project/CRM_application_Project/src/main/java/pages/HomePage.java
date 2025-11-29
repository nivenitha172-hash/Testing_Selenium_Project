package pages;

import base.BasePage;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private By loginLink = By.className("ico-login");
    private By searchBox = By.id("small-searchterms");
    private By searchButton = By.cssSelector("input[type='submit'][value='Search']");

    public void goToLogin() {
        click(loginLink);
    }

    public void search(String keyword) {
        type(searchBox, keyword);
        click(searchButton);
    }
}
