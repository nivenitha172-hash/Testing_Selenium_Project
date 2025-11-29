package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void loginWithValidUser() {
        HomePage home = new HomePage();
        home.goToLogin();

        LoginPage login = new LoginPage();
        // Use a demo account email & password if you have one. Replace below with valid credentials for real test.
        String demoEmail = "testuser@example.com";
        String demoPass = "Password123";
        login.login(demoEmail, demoPass);

        Assert.assertTrue(login.isLoginSuccessful(), "Login should be successful and Logout should be visible.");
    }
}
