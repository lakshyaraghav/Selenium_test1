package tests;

import base.BaseLoggedInTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class ToggleItemsTest extends BaseLoggedInTest {

    @Test
    public void AboutPageCheck() throws InterruptedException {
        driver.findElement(By.xpath("//button[@id=\"react-burger-menu-btn\"]")).click();

        WebElement aboutBtn=driver.findElement(By.xpath("//a[@id=\"about_sidebar_link\"]"));
        aboutBtn.click();

        String urlAbout= driver.getCurrentUrl();
        Assert.assertEquals(urlAbout, "https://saucelabs.com/");
//        Thread.sleep(Duration.ofSeconds(1));
//        driver.navigate().back();

    }

    @Test
    public void LogoutCheck() throws InterruptedException {
        driver.findElement(By.id("react-burger-menu-btn")).click();
//        Thread.sleep(Duration.ofSeconds(2));
        WebElement logBtn=driver.findElement(By.xpath("//a[@id=\"logout_sidebar_link\"]"));
        logBtn.click();
        String urlHomeLogout= driver.getCurrentUrl();
        Assert.assertEquals(urlHomeLogout, "https://www.saucedemo.com/");
    }

}
