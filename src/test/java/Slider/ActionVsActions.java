package Slider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ActionVsActions {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		WebElement mouseHover = driver.findElement(By.xpath("//button[@id='mousehover']"));

		Actions actsClass = new Actions(driver);

		// 1. Difference between build() and perform()

		// actsClass.moveToElement(mouseHover).perform();
		// actsClass.moveToElement(mouseHover).build().perform();

		// 2. Difference between Action Interface and Actions Class
		 Action act = actsClass.moveToElement(mouseHover).build();

		act.perform();

	}

}
