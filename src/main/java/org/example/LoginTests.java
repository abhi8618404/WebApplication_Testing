package org.example;


import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test
    public void loginWithValidCredentials() {
        page.navigate("https://www.saucedemo.com/");
        page.fill("#user-name", "standard_user");
        page.fill("#password", "secret_sauce");
        page.click("#login-button");
        Assert.assertTrue(page.url().contains("inventory"));
    }

    @Test
    public void loginWithInvalidCredentials() {
        page.navigate("https://www.saucedemo.com/");
        page.fill("#user-name", "standard_user");
        page.fill("#password", "wrong_pass");
        page.click("#login-button");
        Assert.assertTrue(page.locator("[data-test='error']").isVisible());
    }

    @Test
    public void loginWithEmptyFields() {
        page.navigate("https://www.saucedemo.com/");
        page.click("#login-button");
        Assert.assertTrue(page.locator("[data-test='error']").isVisible());
    }
}

