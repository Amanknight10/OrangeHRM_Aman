package com.orangehrm.automation.utilities;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * DriverFactory ---------------------------------------------------------
 * Responsible for creating, managing, and destroying the WebDriver instance for
 * each test thread.
 *
 * Uses ThreadLocal to ensure thread-safety for future parallel execution (each
 * test thread gets its own isolated WebDriver instance).
 * ---------------------------------------------------------
 */
public class DriverFactory {

	// ThreadLocal ensures each thread (test) has its own independent driver
	// instance
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	// Holds config.properties values loaded once for the framework
	private static Properties properties;

	/**
	 * Initializes the WebDriver based on the browser value read from
	 * config.properties.
	 */
	public static void initDriver() {

		properties = ConfigReader.getProperties();
		String browserName = properties.getProperty("browser").trim();

		if (browserName.equalsIgnoreCase("chrome")) {

			WebDriverManager.chromedriver().setup();

			ChromeOptions options = new ChromeOptions();

			if (Boolean.parseBoolean(properties.getProperty("headless"))) {
				options.addArguments("--headless=new");
			}

			options.addArguments("--start-maximized");
			options.addArguments("--disable-notifications");
			options.addArguments("--remote-allow-origins=*");

			driver.set(new ChromeDriver(options));

		} else {
			throw new IllegalArgumentException("Browser not supported: " + browserName);
		}

		getDriver().manage().timeouts()
				.implicitlyWait(Duration.ofSeconds(Long.parseLong(properties.getProperty("implicit.wait"))));

		getDriver().manage().timeouts()
				.pageLoadTimeout(Duration.ofSeconds(Long.parseLong(properties.getProperty("pageload.timeout"))));

		getDriver().manage().window().maximize();
	}

	/**
	 * Returns the WebDriver instance bound to the current thread.
	 */
	public static WebDriver getDriver() {
		return driver.get();
	}

	/**
	 * Quits the browser and removes the driver from ThreadLocal to prevent memory
	 * leaks between test runs.
	 */
	public static void quitDriver() {
		if (getDriver() != null) {
			getDriver().quit();
			driver.remove();
		}
	}
}