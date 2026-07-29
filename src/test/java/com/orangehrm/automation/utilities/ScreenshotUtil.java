package com.orangehrm.automation.utilities;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/**
 * ScreenshotUtil ---------------------------------------------------------
 * Captures a screenshot of the current browser state and saves it into the
 * correct folder (Passed / Failed / Skipped) based on test outcome, with a
 * timestamped filename.
 * ---------------------------------------------------------
 */
public class ScreenshotUtil {

	private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

	/**
	 * Captures a screenshot for a PASSED test and saves it into the
	 * Screenshots/Passed folder.
	 *
	 * @param testName the name of the test method/scenario
	 * @return the absolute file path of the saved screenshot
	 */
	public static String capturePassedScreenshot(WebDriver driver, String testName) {
		String path = ConfigReader.getProperties().getProperty("screenshot.passed.path");
		return captureScreenshot(driver, testName, path);
	}

	/**
	 * Captures a screenshot for a FAILED test and saves it into the
	 * Screenshots/Failed folder.
	 *
	 * @param testName the name of the test method/scenario
	 * @return the absolute file path of the saved screenshot
	 */
	public static String captureFailedScreenshot(WebDriver driver, String testName) {
		String path = ConfigReader.getProperties().getProperty("screenshot.failed.path");
		return captureScreenshot(driver, testName, path);
	}

	/**
	 * Captures a screenshot for a SKIPPED test and saves it into the
	 * Screenshots/Skipped folder.
	 *
	 * @param testName the name of the test method/scenario
	 * @return the absolute file path of the saved screenshot
	 */
	public static String captureSkippedScreenshot(WebDriver driver, String testName) {
		String path = ConfigReader.getProperties().getProperty("screenshot.skipped.path");
		return captureScreenshot(driver, testName, path);
	}

	/**
	 * Core private method that performs the actual screenshot capture and file-save
	 * logic. All three public methods above delegate to this, differing only in
	 * destination folder - avoids duplicating capture logic three times.
	 *
	 * @param driver     active WebDriver instance
	 * @param testName   name used as part of the file name
	 * @param folderPath destination folder (Passed/Failed/Skipped)
	 * @return the absolute file path of the saved screenshot, or null if capture
	 *         failed
	 */
	private static String captureScreenshot(WebDriver driver, String testName, String folderPath) {

		if (driver == null) {
			return null;
		}

		try {
			// Cast driver to TakesScreenshot to access screenshot capability
			TakesScreenshot ts = (TakesScreenshot) driver;
			File sourceFile = ts.getScreenshotAs(OutputType.FILE);

			// Build a timestamped, unique file name
			String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMAT);
			String sanitizedTestName = testName.replaceAll("[^a-zA-Z0-9-_]", "_");
			String fileName = sanitizedTestName + "_" + timestamp + ".png";

			// Ensure destination folder exists before copying
			File destinationFolder = new File(folderPath);
			if (!destinationFolder.exists()) {
				destinationFolder.mkdirs();
			}

			File destinationFile = new File(destinationFolder, fileName);

			// Copy the temp screenshot file to the final destination
			FileUtils.copyFile(sourceFile, destinationFile);

			return destinationFile.getAbsolutePath();

		} catch (IOException | ClassCastException e) {
			System.err.println("Screenshot capture failed for test: " + testName + " | Reason: " + e.getMessage());
			return null;
		}
	}
}