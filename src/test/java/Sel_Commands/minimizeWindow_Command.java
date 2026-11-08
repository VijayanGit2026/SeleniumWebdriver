package Sel_Commands;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class minimizeWindow_Command {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.get("https:www.facebook.com");

		Thread.sleep(3000);

		driver.manage().window().maximize();

		Thread.sleep(3000);
		//minimize() -method is used minimize the Window.
		driver.manage().window().minimize(); // minimize command

		System.out.println("Chrome Browser is launched");

	}

}
