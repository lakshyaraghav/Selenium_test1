package listeners;
import base.BaseTest;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.WebDriver;
import utils.ScreenshotUtil;

public class TestListener implements ITestListener{

    @Attachment(value = "Failure Screenshot - {0}", type = "image/png")
    public byte[] attachScreenshotToAllure(String testName, WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getName();
        System.out.println("Test Failed: " + testName);

        try {
            // Safe way to get the driver instance from the test class
            Object testClass = result.getInstance();
            WebDriver driver = ((BaseTest) testClass).driver;

            if (driver != null) {
                ScreenshotUtil.captureScreenshot(driver, testName);
                System.out.println("Screenshot captured for: " + testName);

                io.qameta.allure.Allure.addAttachment("Failure Screenshot - " + testName,
                        new java.io.ByteArrayInputStream(((org.openqa.selenium.TakesScreenshot) driver).getScreenshotAs(org.openqa.selenium.OutputType.BYTES)));

                System.out.println("Screenshot attached to Allure via Direct API!");
            }
        } catch (Exception e) {
            System.out.println("Failed to capture screenshot: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
