package WindowHandling;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SwitchBetweenWindows {
//How to switch between multiple browser windows ?
	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(options);

		// driver.manage().window().maximize();

		driver.get("https://www.facebook.com"); // window 00
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());

		driver.switchTo().newWindow(WindowType.WINDOW).get("https://www.instagram.com"); // window 01
		driver.switchTo().newWindow(WindowType.WINDOW).get("https://www.jio.com"); // window 02
		driver.switchTo().newWindow(WindowType.WINDOW).get("https://www.samsung.com"); // window 03
		driver.switchTo().newWindow(WindowType.WINDOW).get("https://www.wikipedia.com"); // window 04
		

		Set<String> childwindows = driver.getWindowHandles();

		List<String> list = new ArrayList<String>(childwindows);

		driver.switchTo().window(list.get(3)); // Index Selection

		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());

		driver.close(); //index 03 window only closed
		//driver.quit(); //all the opening windows will be closed.


	}

}
