package Scroll;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Scroll_TopOfThePage {

	public static void main(String[] args) throws Exception {
//How to scroll up to the top of the page in Selenium using Java.
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://en.wikipedia.org/wiki/Meta_Platforms");

		JavascriptExecutor jse = (JavascriptExecutor) driver;

		Thread.sleep(3000);
		jse.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		Thread.sleep(3000);
		jse.executeScript("window.scrollTo(document.body.scrollHeight,0)"); // Scroll up to the Top of the page.

	}
}