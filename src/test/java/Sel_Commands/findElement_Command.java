package Sel_Commands;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class findElement_Command {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

//1. Single element -When Single element are present on a web page it returns the Single element.
		driver.get("https://www.facebook.com");
		WebElement singleWebelement = driver.findElement(By.linkText("Forgotten password?"));
		//5. return type is WebElement.
		System.out.println("For Single web element: " +singleWebelement.getText());


//2. Multiple elements -When Multiple elements are present on a web page it returns the first element.
		driver.get("https://www.facebook.com");
		WebElement multipleWebelement = driver.findElement(By.xpath("(//div[@id='pageFooter'])[1] //a"));
		System.out.println("For Multiple web element: "+multipleWebelement.getText()); //4. It can be accessed directly.

//3. No element -When no element is present on a web page it Throws an exception (NoSuchElementException).
		driver.get("https://www.facebook.com");
		WebElement thirdWebelement = driver.findElement(By.id("emailX"));
		thirdWebelement.sendKeys("Facebook");

		System.out.println("Chrome is launched");
	}

}
