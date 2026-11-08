package Scroll;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Scroll_VerticalDirection {

	public static void main(String[] args) throws Exception {
//How to scroll down in a page by specified pixels in Selenium using Java.
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://en.wikipedia.org/wiki/Meta_Platforms");

		JavascriptExecutor jse = (JavascriptExecutor) driver;
//For downward direction
		jse.executeScript("window.scrollBy(0,3000)");
		Thread.sleep(3000);
		jse.executeScript("window.scrollBy(0,6000)");
		Thread.sleep(3000);
		jse.executeScript("window.scrollBy(0,9000)");
// For upward direction
		Thread.sleep(3000);
		jse.executeScript("window.scrollBy(0,-3000)");
		Thread.sleep(3000);
		jse.executeScript("window.scrollBy(0,-6000)");
		Thread.sleep(3000);
		jse.executeScript("window.scrollBy(0,-9000)");

	}
}