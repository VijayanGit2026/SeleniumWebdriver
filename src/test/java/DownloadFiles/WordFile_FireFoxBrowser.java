package DownloadFiles;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.interactions.Actions;

public class WordFile_FireFoxBrowser {
//How to download the files into the custom directory using FireFox Browser ?

	@SuppressWarnings({ })
	public static void main(String[] args) {
		// String Location = System.getProperty("user.dir") + "\\D:\\JavaFiles\\DownloadedBySelenium\\";
		String Location = System.getProperty("user.dir") + "\\SelDownloads\\";

		// For FireFox Browser
		FirefoxProfile profile = new FirefoxProfile();
		//To avoid Download window in FireFox.
		profile.setPreference("browser.helperApps.neverAsk.saveToDisk", "application/msword"); //Mime type -txt,doc,pdf etc
		profile.setPreference("browser.download.folderList", 2);
		// 0 - Desktop, 1 - Downloads. 2 - User Provided Location.
		profile.setPreference("browser.download.dir", Location);

		FirefoxOptions options = new FirefoxOptions();
		options.setProfile(profile);

		//WebDriverManager.firefoxdriver().setup();
		System.setProperty("webdriver,geckodriver","\\C:\\Users\\P Vijayan\\Downloads\\geckodriver-v0.32.2-linux-aarch64\\geckodriver.exe\\");
		WebDriver driver = new FirefoxDriver(options); // Insert 'options' into FireFox() Constructor.

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		driver.get("https://www.flyrnai.org/compleat/ExampleFiles.jsp");

		WebElement doubleClick = driver
				.findElement(By.xpath("//a[normalize-space()='FlyRNAi_data_baseline_vs_EGF.txt']"));
		Actions act = new Actions(driver);
		act.doubleClick(doubleClick).perform();


	}

}
