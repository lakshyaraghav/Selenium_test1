package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

   WebDriver driver;
   public LoginPage(WebDriver driver){
       this.driver= driver;
   }

   By username=By.id("user-name");
   By password=By.id("password");
   By loginBtn = By.id("login-button");

   public void loginToWeb(){
       driver.findElement(username).sendKeys("standard_user");
       driver.findElement(password).sendKeys("secret_sauce");
       driver.findElement(loginBtn).click();
   }
}
