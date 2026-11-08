package Cookies;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandlingCookies {

	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");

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
		Cookie cookieObj = new Cookie("MyCookie123", "123456");
		driver.manage().addCookie(cookieObj);
		cookies = driver.manage().getCookies();
		System.out.println("Size of the Cookie's After Adding New Own Cookie to the browser: " + cookies.size());
		System.out.println("Print All The Cookies After Adding New Own Cookie to the browser: ");
		for (Cookie cookie : cookies) {
			System.out.println(cookie.getName() + " : " + cookie.getValue());

		}

		// 3.a) Delete specific Cookie by using objname.
		driver.manage().deleteCookie(cookieObj);
		cookies = driver.manage().getCookies();
		System.out.println("Size of the Cookie's After Deleting One Cookie from the browser: " + cookies.size());
		cookies = driver.manage().getCookies();
		System.out.println("Print All The Cookies After Deleting One Cookie from the browser: ");
		for (Cookie cookie : cookies) {
			System.out.println(cookie.getName() + " : " + cookie.getValue());

		}

		// 3.b) Delete the specific cookie according to the Name.
		driver.manage().deleteCookieNamed("sb");
		cookies = driver.manage().getCookies();
		System.out.println("Size of the Cookie's After Deleting One Cookie according to the Name: " + cookies.size());

		cookies = driver.manage().getCookies();
		System.out.println("Print All The Cookies After Deleting One Cookie according to the Name from the browser: ");
		for (Cookie cookie : cookies) {
			System.out.println(cookie.getName() + " : " + cookie.getValue());

		}

		// 3.c) Delete all the cookies from the Browser.
		driver.manage().deleteAllCookies();
		cookies = driver.manage().getCookies();
		System.out.println("Size of the Cookie's After Deleting all the Cookies from the browser: " + cookies.size());

		cookies = driver.manage().getCookies();
		System.out.println("Print All The Cookies After Deleting all the Cookies from the browser: ");
		for (Cookie cookie : cookies) {
			System.out.println(cookie.getName() + " : " + cookie.getValue());

		}

		driver.close();
	}

}
