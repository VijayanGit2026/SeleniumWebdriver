package Sel_Commands;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class clear_Command {

	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.get("https:www.facebook.com");

		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("Vijayan");
		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("Vijayan@54321");

		Thread.sleep(3000);

		// clear() method is used to clear the text entered or displayed in the text fields.
		driver.findElement(By.xpath("//input[@id='email']")).clear();

		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='pass']")).clear();

		System.out.println("Chrome Browser is launched");
	}

}
