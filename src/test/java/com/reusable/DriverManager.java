package com.reusable;

import java.io.File;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverManager {

	private static WebDriver driver;

	@Parameters({ "browser" })
	@BeforeSuite(alwaysRun = true)
	public void initializeDriver(String browser) {

		if (browser.equalsIgnoreCase("chrome")) {

			// Set Chrome options
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--remote-allow-origins=*");
			options.addArguments("--start-maximized"); // Maximize browser window

			// Set preferences for download directory
			HashMap<String, Object> chromePrefs = new HashMap<>();
			String path = new File("").getAbsolutePath();
			chromePrefs.put("download.default_directory", path + "/DefaultDownloads");
			options.setExperimentalOption("prefs", chromePrefs);

			// Initialize Chrome driver
			WebDriverManager.chromedriver().clearDriverCache().setup();
			driver = new ChromeDriver(options);

			System.out.println("Chrome browser started successfully");

		}

		else if (browser.equalsIgnoreCase("firefox")) {

			FirefoxOptions options = new FirefoxOptions();
			options.addPreference("browser.download.folderList", 2);
			String path = new File("").getAbsolutePath();
			options.addPreference("browser.download.dir", path + "/DefaultDownloads");
			options.addPreference("browser.helperApps.neverAsk.saveToDisk", "application/pdf");

			WebDriverManager.firefoxdriver().clearDriverCache().setup();
			driver = new FirefoxDriver(options);

			System.out.println("Firefox browser started successfully");

		} else if (browser.equalsIgnoreCase("edge")) {

			EdgeOptions options = new EdgeOptions();
			options.addArguments("--start-maximized"); // Open Edge in maximized window

			HashMap<String, Object> edgePrefs = new HashMap<>();
			String downloadPath = new File("").getAbsolutePath() + "/DefaultDownloads";
			edgePrefs.put("download.default_directory", downloadPath); // Custom download directory
			options.setExperimentalOption("prefs", edgePrefs);

			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver(options);

			System.out.println("Edge browser started successfully");

		} else {

			throw new IllegalArgumentException("Unsupported browser: " + browser);

		}

	}

	public static WebDriver getDriver() {
		return driver;
	}

}
