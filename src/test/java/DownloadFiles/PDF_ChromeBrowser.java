package DownloadFiles;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PDF_ChromeBrowser {

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) throws Exception {
		// String Location = System.getProperty("user.dir") + "\\D:\\JavaFiles\\DownloadedBySelenium\\";
				String Location = System.getProperty("user.dir") + "\\SelDownloads\\";

				// For Chrome Browser
				HashMap preferences = new HashMap();
				preferences.put("plugins.always_open_pdf_externally", true); //For PDF Download.
				preferences.put("download.default_directory", Location);

				ChromeOptions options = new ChromeOptions();
				options.setExperimentalOption("prefs", preferences);

				WebDriverManager.chromedriver().setup();
				WebDriver driver = new ChromeDriver(options); // Insert 'options' into ChromeDriver() Constructor.

				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				driver.manage().window().maximize();
				driver.get("https://www.tutorialspoint.com/selenium/selenium_pdf_version.htm");


				WebElement press = driver.findElement(By.partialLinkText("Download Selenium Tut"));
				press.click();



	}

}
