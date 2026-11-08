package CheckBox;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SelectFirstTwoCheckBoxes {
//How to select first 2 check boxes ?
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://itera-qa.azurewebsites.net/home/automation");

		List<WebElement> checkBoxes = driver
				.findElements(By.xpath("//input[@type='checkbox' and contains(@id,'day')]"));
		System.out.println("Total number of Check Boxes: " + checkBoxes.size());
//Select First 5 check boxes.
		int totalCheckBoxes = checkBoxes.size();
		for (int i = 0; i < totalCheckBoxes; i++) {
			if(i<3) {
				checkBoxes.get(i).click();
			}
		}

	}

}
