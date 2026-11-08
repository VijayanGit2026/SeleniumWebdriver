package Basics;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

// How to Launch browsers in WebDriver?

public class LaunchBrowser {
	
//	ChromeDriver: D:\Automation\WebDrivers\ChromeDriver\chromedriver-win64\chromedriver.exe
//	FirefoxDriver: D:\Automation\WebDrivers\geckodriver.exe
//	EdgeDriver: D:\Automation\WebDrivers\msedgedriver.exe

	public static void main(String[] args) throws InterruptedException {

		// Launch Chrome Browser

		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\WebDrivers\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver1 = new ChromeDriver();

		try {
			driver1.manage().window().maximize();

			driver1.get("https://www.google.com");

			Thread.sleep(2000);

		} finally {
			driver1.quit();
		}

		System.out.println("Chrome Browser is launched");

		// Launch Firefox Browser

		System.setProperty("webdriver.gecko.driver", "D:\\Automation\\WebDrivers\\geckodriver.exe");

		WebDriver driver2 = new FirefoxDriver();

		try {
			driver2.manage().window().maximize();

			driver2.get("https://www.google.com");

			Thread.sleep(2000);

		} finally {
			driver2.quit();
		}

		System.out.println("Firefox Browser is launched");

		// Launch Edge Browser

		System.setProperty("webdriver.edge.driver", "D:\\Automation\\WebDrivers\\msedgedriver.exe");

		WebDriver driver3 = new EdgeDriver();

		try {
			driver3.manage().window().maximize();

			driver3.get("https://www.google.com");

			Thread.sleep(2000);

		} finally {
			driver3.quit();
		}

		System.out.println("Edge Browser is launched");
	}
}