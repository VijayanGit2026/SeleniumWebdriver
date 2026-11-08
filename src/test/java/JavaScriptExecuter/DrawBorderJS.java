package JavaScriptExecuter;

import java.io.File;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DrawBorderJS {
//How to use JavaScriptExecuter in Selenium WebDriver ?
	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");

		// Drawing border and take screenshot
		WebElement logo = driver.findElement(By.xpath("//img[@alt='Facebook']"));
		drawBorder(logo, driver);

		// Take screenshot by element

		WebElement element = driver.findElement(By.xpath("//img[@alt='Facebook']")); // Step 1
		File from = element.getScreenshotAs(OutputType.FILE); // Step.2

		File to = new File("\\C:\\Users\\P Vijayan\\OneDrive\\Desktop\\Screenshot\\FaceBookLogo.png"); // Step.3

		FileUtils.copyFile(from, to); // Step.4

	}

	public static void drawBorder(WebElement element, WebDriver driver) {

		// "arguments[0].style.border='3px solid red'" is an Java Script.

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].style.border='3px solid red'", element);

	}

}
