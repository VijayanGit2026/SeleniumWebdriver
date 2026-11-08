package Sel_Commands;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getFirstSelectedOption_Cmd {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement drpDwn = driver.findElement(By.xpath("//select[@id='multiselect1']"));

		Select select = new Select(drpDwn);

//getFirstSelectedOption():
//	•	Using this method, we can get a First selected option in a dropdown.
//	•	Once the option is fetched, we can apply getText() method to get the text.
//	•	It returns the element as Web Element.
//	•	It does not accept any arguments.

		System.out.println("~~~~~~~~~~getFirstSelectedOption~~~~ Index '0'~~~~~~");
		select.selectByIndex(1); // By HTML index value.

		List<WebElement> selectedOptions1 = select.getAllSelectedOptions(); // getAllSelectedOptions is used.
		System.out.println("Selected Option size: " + selectedOptions1.size());
		for (WebElement selOpts1 : selectedOptions1) {
			System.out.println("Selected option is :" + selOpts1.getText());
		}

		WebElement firstSelectedOption1 = select.getFirstSelectedOption(); // getFirstSelectedOption is used.
		System.out.println("First Selected Option: " + firstSelectedOption1.getText());

		System.out.println("~~~~~~~~~~getFirstSelectedOption~~~~Index '1'~~~~~~");
		select.selectByIndex(2); // By HTML index value.
		List<WebElement> selectedOptions2 = select.getAllSelectedOptions(); // getAllSelectedOptions is used.
		System.out.println("Selected Option size: " + selectedOptions2.size());
		for (WebElement selOpts2 : selectedOptions2) {
			System.out.println("Selected option is :" + selOpts2.getText());
		}

		WebElement firstSelectedOption2 = select.getFirstSelectedOption(); // getFirstSelectedOption is used.
		System.out.println("First Selected Option: " + firstSelectedOption2.getText());

		System.out.println("~~~~~~~~~~getFirstSelectedOption~~~~Index '2'~~~~~~");
		select.selectByIndex(0); // By HTML index value.
		List<WebElement> selectedOptions3 = select.getAllSelectedOptions(); // getAllSelectedOptions is used.
		System.out.println("Selected Option size: " + selectedOptions3.size());
		for (WebElement selOpts3 : selectedOptions3) {
			System.out.println("Selected option is :" + selOpts3.getText());
		}

		WebElement firstSelectedOption3 = select.getFirstSelectedOption(); // getFirstSelectedOption is used.
		System.out.println("First Selected Option: " + firstSelectedOption3.getText());

		System.out.println("~~~~~~~~~~getFirstSelectedOption~~~~Index '3'~~~~~~");
		select.selectByIndex(3); // By HTML index value.
		List<WebElement> selectedOptions4 = select.getAllSelectedOptions(); // getAllSelectedOptions is used.
		System.out.println("Selected Option size: " + selectedOptions4.size());
		for (WebElement selOpts4 : selectedOptions4) {
			System.out.println("Selected option is :" + selOpts4.getText());
		}

		WebElement firstSelectedOption4 = select.getFirstSelectedOption(); // getFirstSelectedOption is used.
		System.out.println("First Selected Option: " + firstSelectedOption4.getText());

	}

}
