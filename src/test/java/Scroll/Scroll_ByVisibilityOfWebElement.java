package Scroll;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Scroll_ByVisibilityOfWebElement {

	public static void main(String[] args) throws Exception {
//How to scroll by the visibility of WebElement on the page in Selenium using Java.
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://en.wikipedia.org/wiki/Meta_Platforms");

		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		// specify the WebElement till which the page has to be scrolled.
		WebElement element = driver.findElement(By.id("Structure")); // till Structure ID.
		Thread.sleep(3000);
		js.executeScript("arguments[0].scrollIntoView();", element);

	}
}