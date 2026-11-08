package DropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BootStrapGenericDD {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hdfcbank.com/");

//Product 1:
		driver.findElement(By.xpath("//div[@class='drp1'] //div[@class='dropdown']")).click();
		List<WebElement> productTypes = driver.findElements(By.xpath("//ul[@class='dropdown1 dropdown-menu']/li"));
		System.out.println("Number of options: " + productTypes.size());
		selectOptionFromDropDown(productTypes, "Vehicle Insurance");

// Product 2:
		driver.findElement(By.xpath("//a[normalize-space()='Select Product']")).click();
		List<WebElement> insidePrdTypes = driver.findElements(By.xpath("//ul[@class='dropdown2 dropdown-menu'] /li"));
		System.out.println("Number of options: " + insidePrdTypes.size());
		selectOptionFromDropDown(insidePrdTypes, "Two Wheeler Insurance");
	}

	public static void selectOptionFromDropDown(List<WebElement> options, String value) {
		for (WebElement ptype1 : options) {
			if (ptype1.getText().equals(value)) {
				System.out.println("Selected text: " + ptype1.getText());
				ptype1.click();
				break;

			}

		}

	}

}
