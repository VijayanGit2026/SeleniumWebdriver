package Sel_Commands;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class get_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		// 1. get(String URL); - Used to load a Web Page in the Current Browser using
		// URL.
		// 2. Use always “http/https”
		driver.get("https:www.facebook.com"); // get() command

		System.out.println("Chrome Browser is launched");

	}

}
