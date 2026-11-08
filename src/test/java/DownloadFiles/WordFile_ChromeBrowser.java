package DownloadFiles;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WordFile_ChromeBrowser {
//How to download the files into the custom directory using Chrome Browser ?

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static void main(String[] args) throws Exception {
		// String Location = System.getProperty("user.dir") + "\\D:\\JavaFiles\\DownloadedBySelenium\\";
		String Location = System.getProperty("user.dir") + "\\SelDownloads\\";

		// For Chrome Browser

		HashMap preferences = new HashMap();
		preferences.put("download.default_directory", Location);

		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", preferences);

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(options); // Insert 'options' into ChromeDriver() Constructor.
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		driver.get("https://www.flyrnai.org/compleat/ExampleFiles.jsp");

		WebElement doubleClick = driver
				.findElement(By.xpath("//a[normalize-space()='FlyRNAi_data_baseline_vs_EGF.txt']"));
		Actions act = new Actions(driver);
		act.doubleClick(doubleClick).perform();

	}

}
