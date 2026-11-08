package WindowHandling;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class getWindowHandleS {
	// 2. getWindowHandles()
	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();
	

		WebDriver driver = new ChromeDriver();

		driver.get("https://nxtgenaiacademy.com/multiplewindows/");

		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(5000);
		WebElement click = driver.findElement(By.xpath("//button[@name='newbrowserwindow123']"));
		click.click();



//First method using 'Set' & 'iterator'
		Set<String> windowIDs = driver.getWindowHandles();
		Iterator<String> itr = windowIDs.iterator();
		String parentID = itr.next();
		String childID = itr.next();

		System.out.println("Parent window ID using Set & Iterator: " + parentID);
		System.out.println("Child window ID using Set & Iterator: " + childID);

//Second method using 'List & ArrayList'

		List<String> windowIDsList = new ArrayList<String>(windowIDs); //converting 'Set' into 'List'...
		String parentWindowID = windowIDsList.get(0); //Parent WindowID
		String childWindowID = windowIDsList.get(1); //Child WindowID
		System.out.print("\n");
		System.out.println("Parent window ID using List & ArrayList: " + parentWindowID);
		System.out.println("Child window ID using List & ArrayList: " + childWindowID);

		Thread.sleep(5000);
		driver.quit();

	}

}
