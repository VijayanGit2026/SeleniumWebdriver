package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getLocation_Command {
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement fbLogo = driver.findElement(By.xpath("//img[@alt='Facebook']"));

//getLocation()
//	•	It returns the ‘X’ and ‘Y’ coordinate positions of the target WebElement.
//	•	The position is calculated relative to the top-left corner of the web page of which
		// the (x, y)coordinates are assumed to be (0, 0).
//	•	It have two methods getX() and getY().

		// getLocation()
		System.out.println("Location(X,Y)is " + fbLogo.getLocation());
		System.out.println("Location(X)is " + fbLogo.getLocation().getX());
		System.out.println("Location(Y) is " + fbLogo.getLocation().getY());

		// getSize()
		System.out.println("Size (Width, Height): " + fbLogo.getSize());
		System.out.println("Size (Width): " + fbLogo.getSize().getWidth());
		System.out.println("Size (Height): " + fbLogo.getSize().getHeight());
	}
}
