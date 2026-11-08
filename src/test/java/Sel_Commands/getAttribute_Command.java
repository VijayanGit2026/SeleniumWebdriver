package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getAttribute_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//getAttribute(): -Used to get the value of a given HTML attribute.
//1. The getAttribute() method is declared in the WebElement interface,
	//and it returns the value of the web element’s attribute as a string.
//It fetches the value of an attribute, in HTML code whatever is present in the left side of ‘=’ is an attribute, value on the right side is an attribute value.
//2. getAttribute () returns ‘null’ if there no such attribute
//3. getAttribute () method will return either “true” or null for attributes whose value is Boolean.
//	o	<input type="text" name="email" id="email" placeholder="Email address or phone number" autofocus="1"
//aria-label="Email address or phone number" >
//	o	getAttribute("aria-label"); // Email address or phone number

		WebElement attributeValue1 = driver.findElement(By.id("email"));
		System.out.println("Result of getAttribute(): " + attributeValue1.getAttribute("aria-label"));
		WebElement attributeValue2 = driver.findElement(By.id("pass"));
		System.out.println("Result of getAttribute(): " + attributeValue2.getAttribute("aria-label"));

		System.out.println("Chrome Browser is launched");

	}

}
