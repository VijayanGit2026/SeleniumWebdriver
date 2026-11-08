package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dragAndDropBy_Command {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.globalsqa.com/demoSite/practice/slider/range.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Slider Drag and Drop
		WebElement minSlider = driver.findElement(By.xpath("//span[1]"));
		WebElement maxSlider = driver.findElement(By.xpath("//span[2]"));

		Actions act = new Actions(driver);

		// 1. For Minimum Slider..
		Thread.sleep(3000);
		System.out.println("Location of the Minimum slider: " + minSlider.getLocation());
		System.out.println("Height & Width of the element: " + minSlider.getSize());
		act.dragAndDropBy(minSlider, 300, 0).perform();
		System.out.println("Location of the Minimum slider: " + minSlider.getLocation());
		System.out.println("Height & Width of the element: " + minSlider.getSize());

		// 2. For Maximum Slider..
		Thread.sleep(3000);
		System.out.println("Location of the Maximum slider: " + maxSlider.getLocation());
		System.out.println("Height & Width of the element: " + maxSlider.getSize());
		act.dragAndDropBy(maxSlider, -300, 0).perform();
		System.out.println("Location of the Maximum slider: " + maxSlider.getLocation());
		System.out.println("Height & Width of the element: " + maxSlider.getSize());

	}

}
