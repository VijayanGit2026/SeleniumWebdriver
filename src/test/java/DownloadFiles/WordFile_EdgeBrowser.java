package DownloadFiles;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;

public class WordFile_EdgeBrowser {
//How to download the files into the custom directory using Edge Browser ?

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static void main(String[] args) {
		// String Location = System.getProperty("user.dir") + "\\D:\\JavaFiles\\DownloadedBySelenium\\";
		String Location = System.getProperty("user.dir") + "\\SelDownloads\\";

		// For Edge Browser

		HashMap preferences = new HashMap();
		preferences.put("download.default_directory", Location);

		EdgeOptions options = new EdgeOptions();
		options.setExperimentalOption("prefs", preferences);

		//WebDriverManager.edgedriver().setup();
		System.setProperty("webdriver.edge.driver",
				"C:\\Users\\P Vijayan\\Downloads\\edgedriver_win32\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver(options); // Insert 'options' into EdgeDriver() Constructor.

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		driver.get("https://www.flyrnai.org/compleat/ExampleFiles.jsp");

		WebElement doubleClick = driver
				.findElement(By.xpath("//a[normalize-space()='FlyRNAi_data_baseline_vs_EGF.txt']"));
		Actions act = new Actions(driver);
		act.doubleClick(doubleClick).perform();


	}

}
