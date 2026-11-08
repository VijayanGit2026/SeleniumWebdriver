package DropDown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutoCompleteGooglePlacesDropDown {
//How to handle Autocomplete Google Places Drop Down in selenium Web driver ?
//We cannot inspect “Google Places Drop Down” elements because these are APIs.
//API elements are unable to inspect, they are dynamically coming from the server at the run time.

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		driver.get("https://www.twoplugs.com/");
		driver.findElement(By.xpath("//a[normalize-space()='Live Posting']")).click(); // Live Posting

		WebElement searchBox = driver.findElement(By.id("autocomplete"));
		searchBox.clear();
		Thread.sleep(5000);
		searchBox.sendKeys("Toronto");

		String text;

		do {

			searchBox.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(3000);
			text = searchBox.getAttribute("value");
			if (text.contains("Toronto, OH, USA")) {

				searchBox.sendKeys(Keys.ENTER);
				Thread.sleep(3000);
				break;
			}
			Thread.sleep(3000);
		} while (!text.isEmpty());
		Thread.sleep(3000);
		driver.close();
	}

}
