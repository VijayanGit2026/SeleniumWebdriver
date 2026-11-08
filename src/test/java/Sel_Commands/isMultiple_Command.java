package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class isMultiple_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

// isMultiple( ):
//•	It is used to verify that the targeted element support, selecting multiple options at the same time or not.
//•	It returns Boolean value “true” when the target element support selecting multiple options else it will return ” false”.

// For Multi Select Drop Down
		WebElement multiSelectDrpDwn = driver.findElement(By.xpath("//select[@id='multiselect1']"));
		Select drpDown1 = new Select(multiSelectDrpDwn);
		System.out.println("Dropdown 01 have Multiple select option: " + drpDown1.isMultiple()); // isMultiple is used.

// For Single Select Drop Down
		WebElement singleSelectDrpDwn = driver.findElement(By.xpath("//select[@id='drop1']"));
		Select drpDown2 = new Select(singleSelectDrpDwn);
		System.out.println("Dropdown 02 have Multiple select option: " + drpDown2.isMultiple()); // isMultiple is used.

	}

}
