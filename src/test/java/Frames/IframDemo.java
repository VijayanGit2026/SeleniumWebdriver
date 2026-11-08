package Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IframDemo {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://selenium08.blogspot.com/2019/11/selenium-iframe.html");


		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@name='iframe_b']")));

		WebElement action = driver.findElement(By.xpath("//input[@placeholder='Enter skills / designations / companies']"));
		action.sendKeys("Testing");
		action.sendKeys(Keys.ENTER);


	}

}
