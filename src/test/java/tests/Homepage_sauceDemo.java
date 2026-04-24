package tests;

import base.BaseLoggedInTest;
import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.HomePage;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Homepage_sauceDemo extends BaseLoggedInTest {


    @Test
    public void firstProductCheck() throws InterruptedException {
//        WebElement firstProdImg = driver.findElement(By.xpath("//a[@id=\"item_4_img_link\"]/img"));
//        String firstProdLabel= driver.findElement(By.xpath("//a[@id=\"item_4_title_link\"]/div[text()=\"Sauce Labs Backpack\"]")).getText();
//        String firstProdDesc= driver.findElement(By.xpath("//*[@id=\"inventory_container\"]/div/div[1]/div[2]/div[1]/div")).getText();

        HomePage home= new HomePage(driver);
        Thread.sleep(Duration.ofSeconds(1));
        Assert.assertTrue(home.getfirstProdImg().isDisplayed(),"Image Found");
        Assert.assertEquals(home.getfirstProdLabel(),"Sauce Labs Backpack");
        Assert.assertEquals(home.getfirstProdDesc(),"carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.");
    }

    @Test
    public void scrollCheck(){

//        WebElement elementFooter= driver.findElement(By.xpath("//footer[@class=\"footer\"]/div[text()=\" Sauce Labs. All Rights Reserved. Terms of Service | Privacy Policy\"]"));
        HomePage home= new HomePage(driver);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);",home.getElementFooter());

    }

    @Test
    public void dropDownSortingCheckLoHi(){
//        WebElement selectDrop= driver.findElement(By.xpath("//select[@class=\"product_sort_container\"]"));
//        Select select= new Select(home.getSelectDrop());
//        select.selectByValue("lohi");
        HomePage home= new HomePage(driver);
        home.selectLowToHigh();

        List<WebElement> priceText= home.getproductPriceText();

        List<Double> actualPrice= new ArrayList<>();

        for (WebElement price:priceText){
            String cprice= price.getText();
            cprice=cprice.replace("$","");
            actualPrice.add(Double.parseDouble(cprice));
        }

        for (int i=0;i<actualPrice.size()-1;i++){
            if (actualPrice.get(i)>actualPrice.get(i+1)){
                System.out.println("This is not correct sorted order");
            }
        }
        System.out.println("This is correctly in sorted order");

        List<Double> sortedPrice= new ArrayList<>(actualPrice);
        Collections.sort(sortedPrice);
        Assert.assertEquals(actualPrice,sortedPrice,"Products are NOT sorted correctly (Low to High)");

    }

    @Test
    public void dropDownSortingCheckHiLo(){

//        WebElement selectDrop=driver.findElement(By.xpath("//select[@class=\"product_sort_container\"]"));
//        Select select= new Select(home.getselectDrop2());
//        select.selectByValue("hilo");

        HomePage home= new HomePage(driver);
        home.selectHighToLow();

        List<WebElement> UiPrice= home.getUiPriceText();
        List<Double> actualPrice= new ArrayList<>();
        for (WebElement price:UiPrice){
            String cprice= price.getText();
            cprice=cprice.replace("$","");
            actualPrice.add(Double.parseDouble(cprice));
        }

        for (int i=0;i<actualPrice.size()-1;i++){
            if (actualPrice.get(i)< actualPrice.get(i+1)){
                System.out.println("Sorting is Not correctly displayed in High to Low order");
            }
        }
        System.out.println("Sorting is correctly displayed in High to Low order");

        List<Double> sortedPrice= new ArrayList<>(actualPrice);
        Collections.sort(sortedPrice,Collections.reverseOrder());
        Assert.assertEquals(actualPrice,sortedPrice,"Sorting in High to low is not working");
    }

    @Test
    public void dropdownSortingCheckZtoA(){

//        WebElement selectDrop=driver.findElement(By.xpath("//select[@class=\"product_sort_container\"]"));
//        Select select= new Select(selectDrop);
//        select.selectByValue("za");
        HomePage home= new HomePage(driver);
        home.selectZtoA();

        List<WebElement> UiName= home.getUiName();

        List<String> actualName= new ArrayList<>();
        for (WebElement name:UiName){
            String cname= name.getText();
            actualName.add(cname);
        }
        for (int i=0;i<actualName.size()-1;i++){
            String current=actualName.get(i);
            String next=actualName.get(i+1);
            if (current.compareToIgnoreCase(next)<0){
                System.out.println("This is Not correctly sorted in Z-A order");
            }
        }
        System.out.println("Products are sorted correctly in Z to A order");
    }

}
