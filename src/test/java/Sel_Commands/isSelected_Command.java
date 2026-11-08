package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class isSelected_Command {
	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//		isSelected() method checks that if an element is selected on the web page or not.
//		It returns a Boolean value (true) if selected, else false for deselected.
//		It can be executed only on a  radio button, checkbox, and Drop-down.


		WebElement radioBtn1 = driver.findElement(By.xpath("//input[@value='radio1']"));
		WebElement radioBtn2 = driver.findElement(By.xpath("//input[@value='radio2']"));
		WebElement radioBtn3 = driver.findElement(By.xpath("//input[@value='radio3']"));

		radioBtn3.click();

		System.out.println("Is Radio Button 01 is selected ? " + radioBtn1.isSelected());
		System.out.println("Is Radio Button 02 is selected ? " + radioBtn2.isSelected());
		System.out.println("Is Radio Button 03 is selected ? " + radioBtn3.isSelected());



	}
}
