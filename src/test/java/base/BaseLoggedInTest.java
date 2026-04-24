package base;

import org.testng.annotations.BeforeMethod;
import pageObject.LoginPage;

public class BaseLoggedInTest extends BaseTest{
    @BeforeMethod
    public void loginToApp(){

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginToWeb();
    }
}
