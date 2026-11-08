package CheckBox;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SelectLastTwoCheckBoxes {
//How to select last 2 check boxes ?
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://itera-qa.azurewebsites.net/home/automation");

		List<WebElement> checkBoxes = driver
				.findElements(By.xpath("//input[@type='checkbox' and contains(@id,'day')]"));
		System.out.println("Total number of Check Boxes: " + checkBoxes.size());
//Formula:Select last 2 check boxes.
		// Total num of Checkboxes - Num of checkboxes want to select = starting index.
		// 7-2=5.
		int totalCheckBoxes = checkBoxes.size();
		for (int i = totalCheckBoxes - 2; i < totalCheckBoxes; i++) { //We can change '2'
			checkBoxes.get(i).click();
		}
	}

}
