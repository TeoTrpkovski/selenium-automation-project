package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestData;

public class LoginTests extends BaseTest {

    @Test(groups = {"smoke"})
    public void testValidLogin() {

        login(TestData.VALID_USERNAME, TestData.VALID_PASSWORD);

        Assert.assertEquals(driver.getTitle(), "Swag Labs");
    }

    @Test(groups = {"regression"})
    public void testInvalidLogin() {

        login(TestData.INVALID_USERNAME, TestData.INVALID_PASSWORD);

        boolean errorVisible = driver.findElement(By.cssSelector("h3[data-test='error']")).isDisplayed();

        Assert.assertTrue(errorVisible);
    }

    @Test(groups = {"regression"})
    public void testLockedUser() {

        login(TestData.LOCKED_USERNAME, TestData.VALID_PASSWORD);

        String errorMessage = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();

        Assert.assertTrue(errorMessage.contains("locked out"));
    }
}

