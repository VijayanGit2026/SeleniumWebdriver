package Sel_Commands;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class fullScreen_Command {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.get("https:www.facebook.com");

		Thread.sleep(3000);

		driver.manage().window().maximize();

		Thread.sleep(3000);
		//fullscreen() -method is used to open an window in Full screen.
		driver.manage().window().fullscreen();// fullscreen() command

		Thread.sleep(3000);

		driver.manage().window().minimize();

		System.out.println("Chrome Browser is launched");

	}

}
