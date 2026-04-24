package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObject.LoginPage;

public class LoginTest extends BaseTest {


    @Test(priority = 1)
    public void validlogin(){
        LoginPage loginPage= new LoginPage(driver);
        loginPage.loginToWeb();

        WebElement elementOpeningPage= driver.findElement(By.xpath("//a[@id=\"item_4_title_link\"]/div[text()=\"Sauce Labs Backpack\"]"));
        Assert.assertTrue(elementOpeningPage.isDisplayed(),"Element is not displayed");
    }

}
