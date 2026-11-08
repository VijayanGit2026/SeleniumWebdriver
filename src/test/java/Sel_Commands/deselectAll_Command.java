package Sel_Commands;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class deselectAll_Command {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement drpDwn = driver.findElement(By.xpath("//select[@id='multiselect1']"));

		Select select = new Select(drpDwn);

		select.selectByVisibleText("Hyundai"); // By HTML Text value.
		select.selectByVisibleText("Volvo");
		select.selectByVisibleText("Audi");
		select.selectByVisibleText("Swift");

		List<WebElement> selectedOptions = select.getAllSelectedOptions(); // getAllSelectedOptions is used.
		System.out.println("Before De-Selection: ");
		System.out.println("Selected Option size: " + selectedOptions.size());
		for (WebElement selOpts : selectedOptions) {
			System.out.println("Selected option is :" + selOpts.getText());
		}

//deselectAll():
//	•	This method de-selects all the selected items.
//	•	 This is only valid when the drop-down element supports multiple selections.

		Thread.sleep(5000);
		select.deselectAll(); // deselectAll() is used.

		List<WebElement> deselectedOptions = select.getAllSelectedOptions(); // getAllSelectedOptions is used.
		System.out.println("After De-Selection: ");
		System.out.println("Selected Option size: " + deselectedOptions.size());
		for (WebElement deselOpts : deselectedOptions) {

			System.out.println("Selected option is :" + deselOpts.getText());
		}
	}

}
