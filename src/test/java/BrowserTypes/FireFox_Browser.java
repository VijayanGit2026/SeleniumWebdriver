package BrowserTypes;

import org.openqa.selenium.By;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class FireFox_Browser {
	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.gecko.driver",
				"C:\\Testing Softwares\\Browser Drivers\\FireFox\\geckodriver-v0.33.0-win64\\geckodriver.exe");

		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.facebook.com");
		driver.findElement(By.id("email")).sendKeys("FireFox Browser");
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
