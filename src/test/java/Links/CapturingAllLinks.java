package Links;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CapturingAllLinks {
//How to capture all the links from Webpage ?
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");

		List<WebElement> links = driver.findElements(By.tagName("a"));

		System.out.println("Size of all links: " + links.size());

		for (WebElement allLinks : links) {

			System.out.println("~~~~~~~~~~~~~~~~~~");
			System.out.println(allLinks.getText()); // To get Link text

			System.out.println(allLinks.getAttribute("href")); // To get Links
			System.out.println("~~~~~~~~~~~~~~~~~~");
		}

	}

}
