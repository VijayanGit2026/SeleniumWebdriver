package Sel_Commands;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class click_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.get("https:www.facebook.com");
		// click() -method is used to perform click operation on any web element.
		driver.findElement(By.linkText("Create new account")).click(); // click() command

		System.out.println("Chrome Browser is launched");
	}

}
