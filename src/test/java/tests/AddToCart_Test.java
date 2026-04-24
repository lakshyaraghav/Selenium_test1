package tests;

import base.BaseLoggedInTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class AddToCart_Test extends BaseLoggedInTest {

    @Test
    public void addToCart() throws InterruptedException {

        WebElement addedCart = driver.findElement(By.xpath("//*[@id=\"item_4_title_link\"]/div"));
        Assert.assertTrue(addedCart.isDisplayed(), "Element found");

        String prd1_name = driver.findElement(By.xpath("//a[@id=\"item_4_title_link\"]/div")).getText();
        driver.findElement(By.xpath("//*[@id=\"add-to-cart-sauce-labs-backpack\"]")).click();
        driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By prd_add_to_cart_name = By.xpath("//a[@id=\"item_4_title_link\"]/div");
        wait.until(ExpectedConditions.visibilityOfElementLocated(prd_add_to_cart_name));

        String prd_add_to_cart_Text = driver.findElement(prd_add_to_cart_name).getText();
        Assert.assertEquals(prd1_name, prd_add_to_cart_Text);

    }

    @Test
    public void removeElementFromCart() throws InterruptedException {
        addToCart();
        driver.findElement(By.xpath("//button[@id=\"remove-sauce-labs-backpack\"]")).click();
        List<WebElement> prd_add_to_cart_name = driver.findElements(By.xpath("//a[@id=\"item_4_title_link\"]/div"));
        Assert.assertTrue(prd_add_to_cart_name.isEmpty());

    }
}
