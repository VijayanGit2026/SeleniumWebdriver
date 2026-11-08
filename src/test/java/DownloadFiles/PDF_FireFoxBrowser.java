package DownloadFiles;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

public class PDF_FireFoxBrowser {

	@SuppressWarnings({ })
	public static void main(String[] args) throws Exception {
		// String Location = System.getProperty("user.dir") + "\\D:\\JavaFiles\\DownloadedBySelenium\\";
		String Location = System.getProperty("user.dir") + "\\SelDownloads\\";

		// For FireFox Browser
		FirefoxProfile profile = new FirefoxProfile();
		profile.setPreference("pdfjs.disabled", true); // For PDF Download.
		// To avoid Download window in FireFox.
		profile.setPreference("browser.helperApps.neverAsk.saveToDisk", "application/pdf"); // Mime type -txt,doc,pdf etc

		profile.setPreference("browser.download.folderList", 2);
		// 0 - Desktop, 1 - Downloads. 2 - User Provided Location.
		profile.setPreference("browser.download.dir", Location);

		FirefoxOptions options = new FirefoxOptions();
		options.setProfile(profile);

//WebDriverManager.firefoxdriver().setup();
		System.setProperty("webdriver.gecko.driver","C:\\Users\\P Vijayan\\Downloads\\geckodriver-v0.32.0-win64\\geckodriver.exe");
		WebDriver driver = new FirefoxDriver(options); // Insert 'options' into FirefoxDriver() Constructor.

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	//driver.manage().window().maximize();
		driver.navigate().to("https://filesamples.com/formats/pdf");
		driver.navigate().refresh();
	//	Thread.sleep(1500);

			driver.findElement(By.xpath("//div[@id='output']//div[2]//a[1]")).click();





	}

}
