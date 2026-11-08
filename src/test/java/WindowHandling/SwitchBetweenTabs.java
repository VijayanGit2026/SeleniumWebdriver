package WindowHandling;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SwitchBetweenTabs {
//How to switch between multiple browser tabs ?
	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();

		// driver.manage().window().maximize();

		driver.get("https://www.facebook.com"); // window 00
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());

		driver.switchTo().newWindow(WindowType.TAB).get("https://www.instagram.com"); // tab 01
		driver.switchTo().newWindow(WindowType.TAB).get("https://www.jio.com"); // tab 02
		driver.switchTo().newWindow(WindowType.TAB).get("https://www.samsung.com"); // tab 03
		driver.switchTo().newWindow(WindowType.TAB).get("https://www.wikipedia.com"); // tab 04

		Set<String> childwindows = driver.getWindowHandles();

		List<String> list = new ArrayList<String>(childwindows);

		driver.switchTo().window(list.get(2)); // Index Selection

		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
	}

}
