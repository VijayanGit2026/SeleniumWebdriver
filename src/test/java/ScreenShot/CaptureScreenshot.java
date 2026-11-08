package ScreenShot;

import java.io.File;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CaptureScreenshot {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		// By using Chrome Driver We didn't done typeCasting(TakesScreenshot) in Step 1.
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://time.is/");
		driver.manage().window().maximize();

		// Full Page Screenshot
		TakesScreenshot ts = driver; // TypeCasting is not Done // Step.1

		File from = ts.getScreenshotAs(OutputType.FILE); // Step.2

		File to = new File("\\C:\\Users\\P Vijayan\\OneDrive\\Desktop\\Screenshot\\Failure.png"); // Step.3

		FileUtils.copyFile(from, to); // Step.4

		driver.close();
	}

}
