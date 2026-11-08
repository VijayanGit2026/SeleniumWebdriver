package Scroll;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class UsingActionClassScroll {

	public static void main(String[] args) throws Exception {
//How to scroll down the page up & down using keys.
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://en.wikipedia.org/wiki/Meta_Platforms");

		Thread.sleep(3000);
		Actions act = new Actions(driver);
		act.sendKeys(Keys.PAGE_DOWN).perform();

		Thread.sleep(3000);
		act.sendKeys(Keys.PAGE_UP).perform();
	}
}