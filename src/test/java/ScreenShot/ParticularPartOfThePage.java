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

public class ParticularPartOfThePage {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://time.is/");
		driver.manage().window().maximize();

		// Particular Par tOf The Page -Screenshot

		WebElement partOfThePage = driver.findElement(By.xpath("(//div[@id='clock0_bg'])[1]")); // Step 1
		File from = partOfThePage.getScreenshotAs(OutputType.FILE); // Step.2

		File to = new File("\\C:\\Users\\P Vijayan\\OneDrive\\Desktop\\Screenshot\\Particular_Part.png"); // Step.3

		FileUtils.copyFile(from, to); // Step.4

		driver.close();
	}

}
