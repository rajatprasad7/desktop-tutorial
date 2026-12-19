package Testcase;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.edge.EdgeOptions;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import Utilis.ReadConfiguration;

public class Baseclass {
	public static WebDriver driver;
	ReadConfiguration r=new ReadConfiguration();
	String browser=r.getBrowser();
	String url=r.getUrl();
	@BeforeTest
	public void browser() {
		switch(browser.toLowerCase()) {
		case "chrome":
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			break;
		case "edge":
		EdgeOptions options = new EdgeOptions();
options.addArguments("--headless=new");
options.addArguments("--disable-gpu");
options.addArguments("--no-sandbox");
driver = new EdgeDriver(options);
		case "firefox":
			driver=new FirefoxDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			break;
		default:
			// Stop early with a clear error if config.properties has an unknown browser name.
			throw new IllegalArgumentException("Unsupported browser: " + browser);
		}
	}
	public void Screenshot() throws IOException {
		// Default wrapper kept for callers that do not pass a test name.
		Screenshot("pok");
	}
	/**
	 * What it does: Saves a screenshot for a test into the Screenshot/ folder.
	 * How it works: Returns null if the browser is closed, cleans unsafe filename characters,
	 * creates the Screenshot/ folder if missing, writes the PNG file, and returns its path.
	 */
	public String Screenshot(String testName) throws IOException {
		if (driver == null) {
			return null;
		}
		// Replace any character that is unsafe for Windows filenames with "_".
		String safeName = (testName == null || testName.isBlank())
				? "screenshot"
				: testName.replaceAll("[^a-zA-Z0-9._-]", "_");
		TakesScreenshot tc = (TakesScreenshot) driver;
		File f1 = tc.getScreenshotAs(OutputType.FILE);
		File f2 = new File(System.getProperty("user.dir") + "/Screenshot/" + safeName + ".png");
		// Make sure the Screenshot/ directory exists before copying the file.
		if (f2.getParentFile() != null) {
			f2.getParentFile().mkdirs();
		}
		FileUtils.copyFile(f1, f2);
		return f2.getAbsolutePath();
	}
	@AfterTest
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

}
