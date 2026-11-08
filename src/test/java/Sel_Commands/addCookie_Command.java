package Sel_Commands;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class addCookie_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// 1.a) Capture size of Default Cookies from the browser.
		Set<Cookie> cookies = driver.manage().getCookies();
		System.out.println("Size of All the cookies:" + cookies.size());

		// 1.b)Print Default Cookies from the browser.
		System.out.println("Print All The Cookies from the browser: ");
		for (Cookie cookie : cookies) {
			System.out.println(cookie.getName() + " : " + cookie.getValue());

		}

		// 2.a) Add new own Cookie to the browser.
		System.out.println("Size of the Cookie's Before Adding New Own Cookie to the browser: " + cookies.size());
		Cookie cookieObj = new Cookie("Own", "Cookie");
		driver.manage().addCookie(cookieObj);
		cookies = driver.manage().getCookies();
		System.out.println("Size of the Cookie's After Adding New Own Cookie to the browser: " + cookies.size());
		System.out.println("Print All The Cookies After Adding New Own Cookie to the browser: ");
		for (Cookie cookie : cookies) {
			System.out.println(cookie.getName() + " : " + cookie.getValue());

		}

		driver.close();

	}

}
