package CheckBox;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AllCheckBoxes {
//2. How to select all the check boxes ?
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://itera-qa.azurewebsites.net/home/automation");

		List<WebElement> checkBoxes = driver
				.findElements(By.xpath("//input[@type='checkbox' and contains(@id,'day')]"));
		System.out.println("Total number of Check Boxes: " + checkBoxes.size());
//Scenerio 01:


 //for (int i = 0; i < checkBoxes.size(); i++) { checkBoxes.get(i).click(); }


//Scenerio 02:

		for (WebElement list : checkBoxes) {

			list.click();
		}
	}

}
