package org.example;


import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductCartTests extends BaseTest {

    @Test
    public void addProductToCart() {
        page.navigate("https://www.saucedemo.com/");
        page.fill("#user-name", "standard_user");
        page.fill("#password", "secret_sauce");
        page.click("#login-button");

        page.click("text=Add to cart");
        Assert.assertTrue(page.locator(".shopping_cart_badge").isVisible());
    }

    @Test
    public void removeProductFromCart() {
        page.navigate("https://www.saucedemo.com/");
        page.fill("#user-name", "standard_user");
        page.fill("#password", "secret_sauce");
        page.click("#login-button");

        page.click("text=Add to cart");
        page.click(".shopping_cart_link");
        page.click("text=Remove");

        Assert.assertFalse(page.locator(".shopping_cart_badge").isVisible());
    }
}
