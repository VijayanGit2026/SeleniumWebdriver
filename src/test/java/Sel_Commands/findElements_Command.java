package Sel_Commands;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class findElements_Command {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();

//1. When Single element are present on a web page it returns the Single element.
		driver.get("https://www.facebook.com");
		List<WebElement> singleWebElement = driver.findElements(By.xpath("//img[@alt='Facebook']"));
		// 4.return type is List <elements>.
		System.out.println("For Single web element: ");
		System.out.println(singleWebElement.size());

//2. When Multiple elements are present on a web page it returns the all elements.
		driver.get("https://www.facebook.com");
		List<WebElement> multipleWebElement = driver.findElements(By.xpath("(//div[@class='_95ke _8opy'])[1] //a"));
		System.out.println("For Multiple Web element: ");
		System.out.println(multipleWebElement.size());

		// 5.Iterate the list of elements and access each item using for/for each loop.
		for (WebElement listOfElements : multipleWebElement) {

			System.out.println(listOfElements.getText());
		}
//3. When no element is present on a web page it doesn’t throw any exception returns zero elements/empty list.
		driver.get("https://www.facebook.com");
		List<WebElement> thirdWebelement = driver.findElements(By.id("emailX"));
		System.out.println("For No Web elements: " + thirdWebelement);
		System.out.println("Size of thirdWebelement is: " + thirdWebelement.size());

		System.out.println("Chrome is launched");
		driver.close();

	}

}
