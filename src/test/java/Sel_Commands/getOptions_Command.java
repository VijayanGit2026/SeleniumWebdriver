package Sel_Commands;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getOptions_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement drpDwn = driver.findElement(By.xpath("//select[@id='multiselect1']"));

		Select select = new Select(drpDwn);

		select.selectByValue("audix"); // By HTML attribute value.

//getOptions():
//		•	Using this method, we can retrieve all the options on a Select tag and returns a list of web elements.
//		•	It returns the elements as List<WebElement>.
//		•	It does not accept any arguments.

		List<WebElement> allOptions = select.getOptions(); // getOptions is used.
		System.out.println("All Options size: " + allOptions.size());
		for (WebElement allOpts : allOptions) {
			System.out.println(allOpts.getText());
		}

	}

}
