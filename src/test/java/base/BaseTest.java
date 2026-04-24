package base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import pageObject.LoginPage;

import java.time.Duration;


public class BaseTest {

    public WebDriver driver;

    @Parameters("browser")
    @BeforeMethod
    public void openWebsite(@Optional("chrome")String browser){

        if(browser.equalsIgnoreCase("chrome")){
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
            driver = new ChromeDriver(options);
        }
        else if(browser.equalsIgnoreCase("safari")){
            driver = new SafariDriver();
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");


    }

//    public void doLogin(){
//        LoginPage loginPage= new LoginPage(driver);
//        loginPage.loginToWeb();
//    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}


