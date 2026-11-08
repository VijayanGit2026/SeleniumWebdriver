package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getTagName_Command {
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//getTagName()
		// 1. This command return the Tag Name of particular Web element.
		// 2. It does not return the value of the name attribute or ID etc.
		// 3. For example: if the code is <input name=”foo”/>, then this command will
		// return the tag, i.e. “input”.

		String tagName = driver.findElement(By.xpath("//img[@alt='Facebook']")).getTagName();
		System.out.println("The tagname of the element is: " + tagName);
	}
}
