package DropDown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutoSuggestDropDown_GoogleSearch {

	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.get("https://www.google.com/");
		// driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.name("q")).sendKeys("java tutorial");
		Thread.sleep(5000);
		List<WebElement> list = driver.findElements(By.xpath("//button[@aria-label='Show Options']"));

		System.out.println("Size of Auto Suggestions: " + list.size());

		for (WebElement items : list) {
			System.out.println(items.getText());
		}
		for (WebElement listItems : list) {
			if (listItems.getText().equals("java tutorial programiz")) {
				listItems.click();
				break;

			}

		}

	}

}
