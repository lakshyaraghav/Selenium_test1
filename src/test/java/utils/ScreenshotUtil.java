package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ScreenshotUtil {
    public static void captureScreenshot(WebDriver driver, String testName) {

        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);

        try {

            Path path = Paths.get("FailureScreenshot/" + testName + ".png");
            Files.createDirectories(path.getParent());
            Files.copy(src.toPath(), path);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
