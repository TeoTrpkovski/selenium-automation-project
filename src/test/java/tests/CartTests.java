package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestData;

import java.util.List;

public class CartTests extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    public void testAddSingleItem() {

        login(TestData.VALID_USERNAME, TestData.VALID_PASSWORD);

        addToCart("add-to-cart-sauce-labs-backpack");

        String cartBadge = driver.findElement(By.className("shopping_cart_badge")).getText();

        Assert.assertEquals(cartBadge, "1");
    }

    @Test(groups = {"regression"})
    public void testAddMultipleItems() {

        login(TestData.VALID_USERNAME, TestData.VALID_PASSWORD);

        addToCart("add-to-cart-sauce-labs-backpack");
        addToCart("add-to-cart-sauce-labs-bike-light");
        addToCart("add-to-cart-sauce-labs-bolt-t-shirt");

        String cartBadge = driver.findElement(By.className("shopping_cart_badge")).getText();

        Assert.assertEquals(cartBadge, "3");
    }

    @Test(groups = {"regression"})
    public void testRemoveFromCart() {

        login(TestData.VALID_USERNAME, TestData.VALID_PASSWORD);

        addToCart("add-to-cart-sauce-labs-backpack");

        driver.findElement(By.id("remove-sauce-labs-backpack")).click();

        List<?> badge = driver.findElements(By.className("shopping_cart_badge"));

        Assert.assertTrue(badge.isEmpty());
    }
}

