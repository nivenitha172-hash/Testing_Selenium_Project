package pages;

import base.BasePage;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private By email = By.id("Email");
    private By password = By.id("Password");
    private By loginButton = By.cssSelector("input.button-1.login-button");

    public void login(String user, String pass) {
        type(email, user);
        type(password, pass);
        click(loginButton);
    }

    public boolean isLoginSuccessful() {
        // DemoWebShop shows "Log out" link when logged in
        return isDisplayed(By.className("ico-logout"));
    }
}
