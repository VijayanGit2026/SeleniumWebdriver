package URL_Links;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SizeAndLocationOfTheElement {
//How to capture Size & Location of the Web element ?
	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.google.co.in/");

		WebElement logo = driver.findElement(By.xpath("//img[@alt='Google']"));

		// For Size Method 1 -getSize()
		System.out.println("Size (Width, Height): " + logo.getSize());
		System.out.println("Size (Width): " + logo.getSize().getWidth());
		System.out.println("Size (Height): " + logo.getSize().getHeight());

		// For Size Method 2 -getSize()
		System.out.println("Size (Width, Height): " + logo.getRect().getDimension());
		System.out.println("Size (Width): " + logo.getRect().getDimension().getWidth());
		System.out.println("Size (Height): " + logo.getRect().getDimension().getHeight());

		// For Location Method 1 -getLocation()
		System.out.println("Location(x,y)" + logo.getLocation());
		System.out.println("Location(x)" + logo.getLocation().getX());
		System.out.println("Location(y)" + logo.getLocation().getY());

		// For Location Method 2 -getRect()

		System.out.println("Location(x)" + logo.getRect().getX());
		System.out.println("Location(y)" + logo.getRect().getY());

		driver.close();

	}

}
