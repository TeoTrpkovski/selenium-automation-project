package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestData;

public class CheckoutTests extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    public void testCompleteCheckout() {

        login(TestData.VALID_USERNAME, TestData.VALID_PASSWORD);

        addToCart("add-to-cart-sauce-labs-backpack");

        driver.findElement(By.className("shopping_cart_link")).click();

        driver.findElement(By.id("checkout")).click();

        driver.findElement(By.id("first-name")).sendKeys("Teo");
        driver.findElement(By.id("last-name")).sendKeys("Test");
        driver.findElement(By.id("postal-code")).sendKeys("1000");

        driver.findElement(By.id("continue")).click();

        boolean overviewVisible = driver.findElement(By.className("summary_info")).isDisplayed();

        Assert.assertTrue(overviewVisible);

        driver.findElement(By.id("finish")).click();

        String successMessage = driver.findElement(By.className("complete-header")).getText();

        Assert.assertEquals(successMessage, "Thank you for your order!");
    }

    @Test(groups = {"regression"})
    public void testCheckoutEmptyForm() {

        login(TestData.VALID_USERNAME, TestData.VALID_PASSWORD);

        addToCart("add-to-cart-sauce-labs-backpack");

        driver.findElement(By.className("shopping_cart_link")).click();

        driver.findElement(By.id("checkout")).click();

        driver.findElement(By.id("continue")).click();

        boolean errorVisible = driver.findElement(By.cssSelector("h3[data-test='error']")).isDisplayed();

        Assert.assertTrue(errorVisible);
    }
}

