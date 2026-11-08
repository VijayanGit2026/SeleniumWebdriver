package CheckBox;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SpecificCheckBox {
//1. How to select specific check box ?
	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://itera-qa.azurewebsites.net/home/automation");

		WebElement cbox = driver.findElement(By.xpath("//input[@id='wednesday']"));

		System.out.println("isDisplayed: " + cbox.isDisplayed());
		System.out.println("isEnabled(): " + cbox.isEnabled());
		System.out.println("isSelected: " + cbox.isSelected());

		cbox.click();

		System.out.println("isDisplayed: " + cbox.isDisplayed());
		System.out.println("isEnabled(): " + cbox.isEnabled());
		System.out.println("isSelected: " + cbox.isSelected());

	}

}
