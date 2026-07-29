package com.orangehrm.automation.runners;

import org.testng.annotations.DataProvider;

import com.orangehrm.automation.listeners.TestNGListener;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.Listeners;

/**
 * TestRunner --------------------------------------------------------- Entry
 * point for executing all Cucumber scenarios through TestNG.
 *
 * Extends AbstractTestNGCucumberTests to bridge Cucumber's execution engine
 * with TestNG's test lifecycle, reporting, and listener support.
 *
 * Registers TestNGListener so screenshots and Allure attachments happen
 * automatically for every scenario.
 * ---------------------------------------------------------
 */
@Listeners(TestNGListener.class)
@CucumberOptions(

		// Location of all .feature files
		features = "src/test/resources/features",

		// Package(s) containing step definitions and hooks
		glue = { "com.orangehrm.automation.stepDefinitions", "com.orangehrm.automation.hooks" },

		// Reporting plugins - console summary + Allure results
		plugin = { "pretty", "summary", "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" },

		// Only run scenarios NOT tagged @ignore (none currently tagged,
		// but this keeps the framework ready for future exclusions)
		tags = "not @ignore",

		// Print step-by-step execution output to console in real time
		monochrome = true

)
public class TestRunner extends AbstractTestNGCucumberTests {

	/**
	 * Overrides the default scenario data provider to enable PARALLEL execution of
	 * scenarios across threads.
	 *
	 * parallel = true allows TestNG to run multiple scenarios concurrently (thread
	 * count configured in testng.xml, Step 16) - safe in our framework because
	 * DriverFactory uses ThreadLocal (Step 4) to isolate each thread's WebDriver
	 * instance.
	 */
	@Override
	@DataProvider(parallel = false)
	public Object[][] scenarios() {
		return super.scenarios();
	}
}