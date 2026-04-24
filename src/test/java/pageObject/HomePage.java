package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver){
        this.driver=driver;
    }

    //Locators
    By firstProdImg = By.xpath("//a[@id=\"item_4_img_link\"]/img");
    By firstProdLabel= By.xpath("//a[@id=\"item_4_title_link\"]/div[text()=\"Sauce Labs Backpack\"]");
    By firstProdDesc= By.xpath("//*[@id=\"inventory_container\"]/div/div[1]/div[2]/div[1]/div");
    By elementFooter = By.xpath("//footer[@class=\"footer\"]/div[text()=\" Sauce Labs. All Rights Reserved. Terms of Service | Privacy Policy\"]");
    By selectDrop= By.xpath("//select[@class=\"product_sort_container\"]");
    By productPriceText= By.xpath("//div[@class=\"inventory_item_price\"]");
    By selectDrop2= By.xpath("//select[@class=\"product_sort_container\"]");
    By uiPriceText= By.xpath("//div[@class=\"inventory_item_price\"]");
    By selectDrop3= By.xpath("//select[@class=\"product_sort_container\"]");
    By uiName=By.xpath("//div[@class=\"inventory_item_name \"]");

    public WebElement getfirstProdImg(){
        return driver.findElement(firstProdImg);
    }

    public  String getfirstProdLabel(){
        return driver.findElement(firstProdLabel).getText();
    }

    public  String getfirstProdDesc(){
        return driver.findElement(firstProdDesc).getText();
    }

    public  WebElement  getElementFooter(){
        return driver.findElement(elementFooter);
    }
    public WebElement getSelectDrop(){
        return driver.findElement(selectDrop);
    }

    public void selectLowToHigh(){
        Select select= new Select(getSelectDrop());
        select.selectByValue("lohi");
    }

    public List<WebElement> getproductPriceText(){
        return driver.findElements(productPriceText);
    }

    public WebElement getselectDrop2(){
        return driver.findElement(selectDrop2);
    }

    public void selectHighToLow(){
        Select select= new Select(getselectDrop2());
        select.selectByValue("hilo");
    }
    public List<WebElement> getUiPriceText(){
        return driver.findElements(uiPriceText);
    }

    public  WebElement getSelectDrop3(){
        return  driver.findElement(selectDrop3);
    }

    public void selectZtoA(){
        Select select= new Select(getSelectDrop3());
        select.selectByValue("za");
    }

    public List<WebElement> getUiName(){
        return driver.findElements(uiName);
    }



}
