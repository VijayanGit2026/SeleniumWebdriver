package Scroll;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Scroll_HorizontalDirection {

	public static void main(String[] args) throws Exception {
//How to scroll down in a page by specified pixels in Selenium using Java.
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.quackit.com/html/codes/horizontal_scroll.cfm");

		JavascriptExecutor jse = (JavascriptExecutor) driver;
//For Right Hand Side.
		jse.executeScript("window.scrollBy(1000,0)");
		Thread.sleep(3000);
		jse.executeScript("window.scrollBy(6000,0)");
		Thread.sleep(3000);
		jse.executeScript("window.scrollBy(8000,0)");
		Thread.sleep(3000);

//For Left Hand Side.
		jse.executeScript("window.scrollBy(-2000,0)");
		Thread.sleep(3000);
		jse.executeScript("window.scrollBy(-6000,0)");
		Thread.sleep(3000);
		jse.executeScript("window.scrollBy(-8000,0)");
		Thread.sleep(1000);
		driver.close();
	}
}