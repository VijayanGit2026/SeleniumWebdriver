package Sel_Commands;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class deleteAllCookies_Command {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com/");

		// 1.a) Capture size of Default Cookies from the browser.
		Set<Cookie> cookies = driver.manage().getCookies();
		System.out.println("Size of All the cookies:" + cookies.size());

		// 1.b)Print Default Cookies from the browser.
		System.out.println("Print All The Cookies from the browser: ");
		for (Cookie cookie : cookies) {
			System.out.println(cookie.getName() + " : " + cookie.getValue());

		}

		Thread.sleep(3000);

		// 2. Delete all the cookies from the Browser.
		driver.manage().deleteAllCookies();
		cookies = driver.manage().getCookies();
		System.out.println("Size of the Cookie's After Deleting all the Cookies from the browser: " + cookies.size());

		cookies = driver.manage().getCookies();
		System.out.println("Print All The Cookies After Deleting all the Cookies from the browser: ");
		for (Cookie cookie : cookies) {
			System.out.println(cookie.getName() + " : " + cookie.getValue());

		}



	}

}
