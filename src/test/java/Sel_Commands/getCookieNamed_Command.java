package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getCookieNamed_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// To get particular cookie details we should use getCookieNamed().
		Cookie cookie = driver.manage().getCookieNamed("OGPC"); // getCookieNamed is used.

		System.out.println("Cookie Name: " + cookie.getName());
		System.out.println("Cookie Value: " + cookie.getValue());
		System.out.println("Cookie Domain: " + cookie.getDomain());
		System.out.println("Cookie Path: " + cookie.getPath());
		System.out.println("Cookie Expiry Date: " + cookie.getExpiry());
		System.out.println("-----------------------");

		driver.close();
	}

}
