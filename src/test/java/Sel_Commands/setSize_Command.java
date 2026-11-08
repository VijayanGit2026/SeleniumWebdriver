package Sel_Commands;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class setSize_Command {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.get("https:www.facebook.com");

		Thread.sleep(3000);

		//setSize() method is used to set the window size by customize option.
		org.openqa.selenium.Dimension dim = new org.openqa.selenium.Dimension(350, 850);
		driver.manage().window().setSize(dim);

		System.out.println("Chrome Browser is launched");

	}

}
