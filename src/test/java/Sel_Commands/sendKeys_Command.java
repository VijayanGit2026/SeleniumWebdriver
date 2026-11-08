package Sel_Commands;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class sendKeys_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.get("https:www.facebook.com");

		//1. It is used to provide the input value on the text field.
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("Vijayan"); // sendKeys() command
		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("Vijayan@54321"); // sendKeys() command

		//2. It also used to do Keyboard operations.
		driver.findElement(By.name("login")).sendKeys(Keys.ENTER); // sendKeys() command


		System.out.println("Chrome Browser is launched");
	}

}
