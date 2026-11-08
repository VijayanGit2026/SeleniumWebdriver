package WindowHandling;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getWindowHandle {
	// 1. getWindowHandle()
	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.get("https:www.flipkart.com");

		String windowID = driver.getWindowHandle();
		System.out.println("Single window ID: " + windowID);
		// First execution:
		// CDwindow-EA95313DF076DB9FF5A5AF8BDDB98B38
		// Second Execution:
		// CDwindow-6BF23A6DBC18A95FE15C88E8233E6BAE

	}

}
