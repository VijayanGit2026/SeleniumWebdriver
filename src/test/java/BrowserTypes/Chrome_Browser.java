package BrowserTypes;

import org.openqa.selenium.By;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Chrome_Browser {
	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Testing Softwares\\Browser Drivers\\Chrome\\chromedriver-win32\\chromedriver-win32\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.facebook.com");
		driver.findElement(By.id("email")).sendKeys("Chrome Browser");
		driver.findElement(By.id("pass")).sendKeys("Test@123456");
		System.out.println("Title of the web page: " + driver.getTitle());
		System.out.println("CurrentUrl of the web page: " + driver.getCurrentUrl());

		Capabilities cap = ((RemoteWebDriver) driver).getCapabilities();
		String browserName = cap.getBrowserName().toLowerCase();
		System.out.println("Browser Name: " + browserName);
		String os = cap.getPlatformName().toString();
		System.out.println("Operating System: " + os);
		String version = cap.getBrowserVersion().toString();
		System.out.println("Browser Version: " + version);

		Thread.sleep(10000);
		driver.quit();

	}

}
