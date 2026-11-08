package Scroll;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Scroll_BottomToThePage {

	public static void main(String[] args) throws Exception {
//How to scroll down to the bottom of the page in Selenium using Java.
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://en.wikipedia.org/wiki/Meta_Platforms");

		Thread.sleep(3000);
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		// get the height of the webpage and scroll to the end
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)"); // Scroll up to the Top of the page.

	}
}