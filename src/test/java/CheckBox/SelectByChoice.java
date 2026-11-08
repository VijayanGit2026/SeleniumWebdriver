package CheckBox;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SelectByChoice {
//How to select multiple check boxes by choice?
	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://itera-qa.azurewebsites.net/home/automation");

		List<WebElement> checkBoxes = driver
				.findElements(By.xpath("//input[@type='checkbox' and contains(@id,'day')]"));
		System.out.println("Total number of Check Boxes: " + checkBoxes.size());

		// Select Multiple check boxes by choice ..
		// Monday or Sunday
		for (WebElement cBox : checkBoxes) {
			String chkBoxName = cBox.getAttribute("id");

			Thread.sleep(3000);

			if (chkBoxName.equals("monday") || chkBoxName.equals("saturday")) { // 'or' is used
				cBox.click();
			}
			//System.out.println(chkBoxName);
		}

	}

}
