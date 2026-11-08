package Links;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrokenLinks {
//What is broken link ? How to check broken links ?
	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://www.deadlinkcity.com/");

		List<WebElement> links = driver.findElements(By.tagName("a"));

		int brokenlinks = 0;
		for (WebElement element : links) {
			String url = element.getAttribute("href"); // 1. Need to covert from String into URL format.
			if (url == null || url.isEmpty()) { // 3.If the URL is null or Empty, skip the steps after this.
				System.out.println("URL is empty");
				continue;
			}
			//URL link = new URL(url); (@deprecated)
			   URI uri = new URI(url);
               URL link = uri.toURL(); // 2. Converting into URL format
			try {
				HttpURLConnection httpconnect = (HttpURLConnection) link.openConnection();
				httpconnect.connect();
// 4. Methods in the HttpURLConnection class will send HTTP requests and capture the HTTP response code.
//Therefore,the output of openConnection() method (URLConnection) is type casted to HttpURLConnection.
				if (httpconnect.getResponseCode() >= 400) { // greater than 400 means Broken Link else valid link..

					System.out.println(httpconnect.getResponseCode() + url + " is a" + "  Broken Link");
					brokenlinks++;

				} else {
					System.out.println(httpconnect.getResponseCode() + url + " is a" + "  Valid Link");
				}
			} catch (Exception e) {

			}
		}
		System.out.println("Number of Broken Links: " + brokenlinks);
		driver.quit();
	}

}
