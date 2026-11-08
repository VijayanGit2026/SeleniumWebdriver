package Slider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SliderDemo {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		driver.manage().window().maximize();

		//1. For Minimum Slider..
		WebElement minSlider = driver.findElement(By.xpath("(//span)[1]"));

		System.out.println("Location of the Minimum slider: " +minSlider.getLocation());
		System.out.println("Height & Width of the element: "+minSlider.getSize());

		Actions act1 = new Actions(driver);
		act1.dragAndDropBy(minSlider, 100, 0).perform();

		System.out.println("Location of the Minimum slider: " +minSlider.getLocation());
		System.out.println("Height & Width of the element: "+minSlider.getSize());

		//2. For Maximum Slider..
		WebElement maxSlider = driver.findElement(By.xpath("(//span)[2]"));
		System.out.println("Location of the Maximum slider: " +maxSlider.getLocation());
		System.out.println("Height & Width of the element: "+maxSlider.getSize());

		Actions act2 = new Actions(driver);
		act2.dragAndDropBy(maxSlider, -100, 0).perform();

		System.out.println("Location of the Maximum slider: " +maxSlider.getLocation());
		System.out.println("Height & Width of the element: "+maxSlider.getSize());
	}

}
