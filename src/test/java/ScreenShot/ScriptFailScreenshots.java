package ScreenShot;

import java.io.File;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ScriptFailScreenshots {
	WebDriver driver;

	@BeforeMethod
	public void setup() {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Testing Softwares\\Browser Drivers\\Chrome\\chromedriver_win32\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}

	@Test
	public void exampleTest() throws Throwable {
		String expectedResult = driver.getTitle();
		String actualResult = "Facebookk – log in or sign up"; // Fails intentionally

		if (!expectedResult.equals(actualResult)) {
			takeScreenshot("Failure.png");
		}
		Assert.assertEquals(actualResult, expectedResult);
	}

	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

	private void takeScreenshot(String fileName) throws Throwable {

		TakesScreenshot ts = (TakesScreenshot) driver;
		File screenshot = ts.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\P Vijayan\\OneDrive\\Desktop\\Screenshot\\" + fileName);
		FileUtils.copyFile(screenshot, destination);

	}
}
