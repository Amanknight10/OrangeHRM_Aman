package com.orangehrm.automation.hooks;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.orangehrm.automation.utilities.ConfigReader;
import com.orangehrm.automation.utilities.DriverFactory;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Hooks --------------------------------------------------------- Cucumber
 * lifecycle hooks - executed automatically before and after EVERY scenario,
 * regardless of which feature file it belongs to.
 *
 * Responsible for: - Initializing the WebDriver before each scenario -
 * Navigating to the application URL - Quitting the WebDriver after each
 * scenario - Logging scenario start/end and outcome
 * ---------------------------------------------------------
 */
public class Hooks {

	private static final Logger logger = LogManager.getLogger(Hooks.class);

	/**
	 * Runs before every scenario. Initializes the browser and navigates to the
	 * application URL defined in config.properties.
	 */
	@Before
	public void setUp(Scenario scenario) {
		logger.info("---------- STARTING SCENARIO: " + scenario.getName() + " ----------");

		DriverFactory.initDriver();

		String url = ConfigReader.getProperties().getProperty("url");
		DriverFactory.getDriver().get(url);

		logger.info("Navigated to application URL: " + url);
	}

	/**
	 * Runs after every scenario. Logs the final scenario outcome and quits the
	 * browser, regardless of whether the scenario passed or failed.
	 */
	@After
	public void tearDown(Scenario scenario) {
		if (scenario.isFailed()) {
			logger.error("SCENARIO FAILED: " + scenario.getName());
		} else {
			logger.info("SCENARIO PASSED: " + scenario.getName());
		}

		logger.info("---------- ENDING SCENARIO: " + scenario.getName() + " ----------");

		DriverFactory.quitDriver();
	}
}