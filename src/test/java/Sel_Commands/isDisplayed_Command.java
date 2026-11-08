package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class isDisplayed_Command {
	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//isDisplayed() method is used to check whether an element is displayed on a web page or not.
//It returns a Boolean value (true) if the target element is displayed otherwise returns false.

		// Before Hiding textbox
		WebElement textIputBox = driver.findElement(By.xpath("//input[@id='displayed-text']"));
		textIputBox.sendKeys("Selenium");

		driver.findElement(By.cssSelector("#show-textbox")).click(); // Show click

		System.out.println("The given text to the textbox is: " + textIputBox.getAttribute("value"));
		System.out.println("Is Text box is Displaying ? " + textIputBox.isDisplayed());

		Thread.sleep(2000);

		// After Hiding textbox
		driver.findElement(By.cssSelector("#hide-textbox")).click(); // Hide click

		System.out.println("Is Text box is Displaying ? " + textIputBox.isDisplayed());

	}
}
