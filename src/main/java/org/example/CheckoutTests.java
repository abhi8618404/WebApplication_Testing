package org.example;


import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTests extends BaseTest {

    @Test
    public void completeCheckoutFlow() {
        page.navigate("https://www.saucedemo.com/");
        page.fill("#user-name", "standard_user");
        page.fill("#password", "secret_sauce");
        page.click("#login-button");

        page.click("text=Add to cart");
        page.click(".shopping_cart_link");
        page.click("#checkout");

        page.fill("#first-name", "Abhi");
        page.fill("#last-name", "Test");
        page.fill("#postal-code", "560001");
        page.click("#continue");

        page.click("#finish");

        Assert.assertTrue(page.locator(".complete-header").isVisible());
    }
}
