package Sel_Commands;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

//navigate.to, navigate.back, navigate.forward, naviagte.refresh.
public class navigate_Commands {

	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https:www.facebook.com");

//1. navigate.to() method is used to open a new webpage by accepting String as parameter and URL instance as parameter.
		driver.navigate().to("https:www.amazon.com");
		Thread.sleep(3000);

//2. navigate.backward() method is used to navigate the one page backward as per browser history context.
		driver.navigate().back(); // facebook
		Thread.sleep(3000);

//3. navigate.forward() method is used to navigate one page forward as per browser history context.
		driver.navigate().forward(); // amazon
		Thread.sleep(3000);
//4. navigate.refresh() method is used to refresh the current page thereby reloading all WebElements.
		driver.navigate().refresh();
		Thread.sleep(3000);

// We can also pass URL instance a parameter.

		String url = "http://www.google.com";
		driver.navigate().to(url);
		Thread.sleep(3000);
		driver.close();

	}

}
