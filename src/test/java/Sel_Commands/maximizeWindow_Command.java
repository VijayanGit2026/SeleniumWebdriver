package Sel_Commands;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class maximizeWindow_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.get("https:www.facebook.com");

		//maximize() -method is used Maximize the Window.
		driver.manage().window().maximize(); //maximize command

		System.out.println("Chrome Browser is launched");


	}

}
