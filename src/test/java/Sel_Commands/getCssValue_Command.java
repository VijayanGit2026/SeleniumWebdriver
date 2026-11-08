package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getCssValue_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

// getCssValue()
	// • It is used to get the value of the CSS properties like color, font-size  etc.

		WebElement findCssValue = driver.findElement(By.xpath("//img[@alt='Facebook']"));
		System.out.println("Height: " + findCssValue.getCssValue("height"));
		System.out.println("Margin: " + findCssValue.getCssValue("margin"));
		String x1 = findCssValue.getCssValue("font-size");
		System.out.println(x1);
		String x2 = findCssValue.getCssValue("color");
		System.out.println(x2);
		String x3 = findCssValue.getCssValue("font-weight");
		System.out.println(x3);
		String x4 = findCssValue.getCssValue("font-family");
		System.out.println(x4);
		String x5 = findCssValue.getCssValue("background");
		System.out.println(x5);

	}

}
