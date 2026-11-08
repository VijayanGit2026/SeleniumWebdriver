package Locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class partialLinkText {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.facebook.com/");

		WebElement value = driver.findElement(By.partialLinkText("Forgotten pass"));// PartialLinkText Locator
		System.out.println(value.getText());
		value.click();

		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());

	}

}
