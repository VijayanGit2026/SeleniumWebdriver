package DownloadFiles;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class PDF_EdgeBrowser {

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) throws Exception {
		// String Location = System.getProperty("user.dir") + "\\D:\\JavaFiles\\DownloadedBySelenium\\";
		String Location = System.getProperty("user.dir") + "\\SelDownloads\\";

		// For Edge Browser
		HashMap preferences = new HashMap();
		preferences.put("plugins.always_open_pdf_externally", true); // For PDF Download.
		preferences.put("download.default_directory", Location);

		EdgeOptions options = new EdgeOptions();
		options.setExperimentalOption("prefs", preferences);

		// WebDriverManager.edgedriver().setup();
		System.setProperty("webdriver.edge.driver",
				"C:\\Users\\P Vijayan\\Downloads\\edgedriver_win32\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver(options); // Insert 'options' into EdgeDriver() Constructor.

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));

		driver.get("https://filesamples.com/formats/pdf");
driver.navigate().refresh();
	driver.findElement(By.xpath("//div[@id='output']//div[2]//a[1]")).click();

	}

}
