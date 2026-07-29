package com.orangehrm.automation.listeners;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.orangehrm.automation.utilities.DriverFactory;
import com.orangehrm.automation.utilities.ScreenshotUtil;

import io.qameta.allure.Allure;

/**
 * TestNGListener ---------------------------------------------------------
 * Implements ITestListener to automatically hook into every test's lifecycle.
 * Captures a screenshot for every outcome (Passed / Failed / Skipped) and
 * attaches it to the Allure report - without any Step Definition needing to
 * call this manually.
 *
 * Registered globally via testng.xml (Step 15).
 * ---------------------------------------------------------
 */
public class TestNGListener implements ITestListener {

	private static final Logger logger = LogManager.getLogger(TestNGListener.class);

	/**
	 * Fired once, before any test in the suite runs.
	 */
	@Override
	public void onStart(ITestContext context) {
		logger.info("========== TEST SUITE STARTED: " + context.getName() + " ==========");
	}

	/**
	 * Fired once, after all tests in the suite have finished.
	 */
	@Override
	public void onFinish(ITestContext context) {
		logger.info("========== TEST SUITE FINISHED: " + context.getName() + " ==========");
	}

	/**
	 * Fired when an individual test passes.
	 */
	@Override
	public void onTestSuccess(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		logger.info("TEST PASSED: " + testName);

		captureAndAttachScreenshot(testName, "PASSED");
	}

	/**
	 * Fired when an individual test fails.
	 */
	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		logger.error("TEST FAILED: " + testName, result.getThrowable());

		captureAndAttachScreenshot(testName, "FAILED");
	}

	/**
	 * Fired when an individual test is skipped.
	 */
	@Override
	public void onTestSkipped(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		logger.warn("TEST SKIPPED: " + testName);

		captureAndAttachScreenshot(testName, "SKIPPED");
	}

	/**
	 * Shared private method: captures a screenshot into the correct outcome-based
	 * folder (via ScreenshotUtil), then additionally attaches that same screenshot
	 * to the live Allure report using Allure's attachment API.
	 *
	 * @param testName the test/scenario name
	 * @param status   "PASSED", "FAILED", or "SKIPPED"
	 */
	private void captureAndAttachScreenshot(String testName, String status) {

		WebDriver driver = DriverFactory.getDriver();

		if (driver == null) {
			logger.warn("Driver is null - skipping screenshot for: " + testName);
			return;
		}

		String screenshotPath;

		switch (status) {
		case "PASSED":
			screenshotPath = ScreenshotUtil.capturePassedScreenshot(driver, testName);
			break;
		case "FAILED":
			screenshotPath = ScreenshotUtil.captureFailedScreenshot(driver, testName);
			break;
		case "SKIPPED":
			screenshotPath = ScreenshotUtil.captureSkippedScreenshot(driver, testName);
			break;
		default:
			logger.warn("Unknown status '" + status + "' - screenshot not captured.");
			return;
		}

		if (screenshotPath == null) {
			logger.warn("Screenshot capture returned null for: " + testName);
			return;
		}

		attachScreenshotToAllure(screenshotPath, testName);
	}

	/**
	 * Reads the saved screenshot file from disk and attaches its bytes to the
	 * currently running Allure test result, so the image appears inline in the HTML
	 * report.
	 */
	private void attachScreenshotToAllure(String screenshotPath, String testName) {
		try {
			byte[] screenshotBytes = Files.readAllBytes(new File(screenshotPath).toPath());
			Allure.addAttachment(testName + " - Screenshot", new ByteArrayInputStream(screenshotBytes));
		} catch (IOException e) {
			logger.error("Failed to attach screenshot to Allure for test: " + testName, e);
		}
	}
}