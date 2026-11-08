package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getSize_Command {
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement fbLogo = driver.findElement(By.xpath("//img[@alt='Facebook']"));
//getSize()
//		•	It returns the width and height of the target WebElement.
//		•	It have three methods getSize(), getWidth() and getHeight().

		// getSize()
		System.out.println("Size (Width, Height): " + fbLogo.getSize());
		System.out.println("Size (Width): " + fbLogo.getSize().getWidth());
		System.out.println("Size (Height): " + fbLogo.getSize().getHeight());

		// getLocation()
		System.out.println("Location(X,Y)is " + fbLogo.getLocation());
		System.out.println("Location(X)is " + fbLogo.getLocation().getX());
		System.out.println("Location(Y) is " + fbLogo.getLocation().getY());

	}
}
