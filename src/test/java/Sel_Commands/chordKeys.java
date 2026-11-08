package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class chordKeys {

	@SuppressWarnings("unused")
	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://www.google.com/");

		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@title='Search']")).sendKeys("Manual Testing");
		Actions act = new Actions(driver);

//chord()
//chord() method helps to press multiple keys simultaneously.
//It accepts the sequence of keys or strings as a parameter to the method.
//To press CTRL+A, it takes, Keys. CONTROL, "a" as parameters.

		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@title='Search']")).sendKeys(Keys.chord(Keys.CONTROL, "a"));

		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@title='Search']")).sendKeys("Automation Testing");

	}

}
