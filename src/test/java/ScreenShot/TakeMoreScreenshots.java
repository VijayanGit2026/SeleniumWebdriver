package ScreenShot;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TakeMoreScreenshots {
    private WebDriver driver;
    private int counter = 1;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://time.is/");
        driver.manage().window().maximize();
    }

    @Test(priority = 3, invocationCount = 5, description = "Method 01: System.currentTimeMillis()")
    public void method01() throws Throwable {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File from = ts.getScreenshotAs(OutputType.FILE);
        File to = new File("C:\\Users\\P Vijayan\\OneDrive\\Desktop\\Screenshot\\Failure" +
                System.currentTimeMillis() + ".png");
        FileUtils.copyFile(from, to);
    }

    @Test(priority = 1, invocationCount = 5, description = "Method 02: Using Counter")
    public void method02() throws Throwable {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File from = ts.getScreenshotAs(OutputType.FILE);
        File to = new File("C:\\Users\\P Vijayan\\OneDrive\\Desktop\\Screenshot\\Failure" + counter + ".png");
        counter++;
        FileUtils.copyFile(from, to);
    }

    @Test(priority = 2, invocationCount = 5, description = "Method 03: Using Date and Time")
    public void method03() throws Throwable {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss");
        String date = dateFormat.format(new Date());

        TakesScreenshot ts = (TakesScreenshot) driver;
        File from = ts.getScreenshotAs(OutputType.FILE);
        File to = new File("C:\\Users\\P Vijayan\\OneDrive\\Desktop\\Screenshot\\Failure " + date + ".png");
        FileUtils.copyFile(from, to);
    }

    @AfterMethod
    public void tearDown() {
       // driver.quit();
    }
}
