package ScreenShot;

import java.io.File;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SpecificWebElementOnAPage {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://time.is/");
		driver.manage().window().maximize();

		// Specific Web Elementof The Page -Screenshot

		WebElement element = driver.findElement(By.xpath("//a[@title='Time.is']")); // Step 1
		File from = element.getScreenshotAs(OutputType.FILE); // Step.2

		File to = new File("\\C:\\Users\\P Vijayan\\OneDrive\\Desktop\\Screenshot\\WebElement.png"); // Step.3

		FileUtils.copyFile(from, to); // Step.4

		driver.close();
	}

}
