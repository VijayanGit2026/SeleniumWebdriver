package DropDown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutoSuggestDropDown_BingSearch {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.get("https://www.bing.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//textarea[@id='sb_form_q']")).sendKeys("selenium");
		List<WebElement> list = driver.findElements(By.xpath("//span [@class='sa_tm_text']"));
		System.out.println("Size of Auto Suggestions: " + list.size());

		for (WebElement items : list) {
			System.out.println(items.getText());
		}
		for (WebElement listItems : list) {
			if (listItems.getText().equals("selenium tutorial")) {
				listItems.click();
				break;

			}
			//System.out.println("Selected Text: " + listItems.getText());
		}

	}

}
