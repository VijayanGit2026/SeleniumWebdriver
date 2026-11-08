package Sel_Commands;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class selectByVisibleText_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


		WebElement drpDwn = driver.findElement(By.xpath("//select[@id='multiselect1']"));

		Select select = new Select(drpDwn);

		select.selectByVisibleText("Hyundai"); //By HTML Text value.

		List<WebElement> selectedOptions = select.getAllSelectedOptions(); // getAllSelectedOptions is used.
		System.out.println("Selected Option size: " + selectedOptions.size());
		for (WebElement selOpts : selectedOptions) {
			System.out.println("Selected option is :" + selOpts.getText());
		}

		WebElement firstSelectedOption = select.getFirstSelectedOption(); // getFirstSelectedOption is used.
		System.out.println("First Selected Option: " + firstSelectedOption.getText());

		List<WebElement> allOptions = select.getOptions(); // getOptions is used.
		System.out.println("All Options size: " + allOptions.size());
		for (WebElement allOpts : allOptions) {
			System.out.println(allOpts.getText());
		}

	}

}
