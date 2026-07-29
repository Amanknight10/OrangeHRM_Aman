package com.orangehrm.automation.stepDefinitions;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import com.orangehrm.automation.pages.DashboardPage;
import com.orangehrm.automation.pages.LoginPage;
import com.orangehrm.automation.utilities.ConfigReader;
import com.orangehrm.automation.utilities.DriverFactory;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * LoginSteps --------------------------------------------------------- Step
 * Definitions implementing the Gherkin steps declared in Login.feature.
 *
 * Delegates all UI interaction to LoginPage / DashboardPage. Contains
 * business-flow orchestration and assertions only - no raw Selenium calls.
 * ---------------------------------------------------------
 */
public class LoginSteps {

	private static final Logger logger = LogManager.getLogger(LoginSteps.class);

	private LoginPage loginPage;
	private DashboardPage dashboardPage;

	// ================= BACKGROUND STEP =================

	@Given("user is on the OrangeHRM login page")
	public void user_is_on_the_orangehrm_login_page() {
		loginPage = new LoginPage(DriverFactory.getDriver());
		boolean isDisplayed = loginPage.isLoginPageDisplayed();

		logger.info("Verifying login page is displayed: " + isDisplayed);
		Assert.assertTrue(isDisplayed, "Login page was not displayed as expected.");
	}

	// ================= LOGIN ACTIONS =================

	@When("user enters valid username and password")
	public void user_enters_valid_username_and_password() {
		String username = ConfigReader.getProperties().getProperty("username");
		String password = ConfigReader.getProperties().getProperty("password");

		logger.info("Entering credentials for user: " + username);
		loginPage.enterUsername(username);
		loginPage.enterPassword(password);
	}

	@And("user clicks the login button")
	public void user_clicks_the_login_button() {
		logger.info("Clicking the Login button.");
		loginPage.clickLoginButton();
		dashboardPage = new DashboardPage(DriverFactory.getDriver());
	}

	// ================= DASHBOARD ASSERTIONS =================

	@Then("user should be navigated to the dashboard")
	public void user_should_be_navigated_to_the_dashboard() {
		boolean isDashboardDisplayed = dashboardPage.isDashboardDisplayed();

		logger.info("Verifying dashboard navigation: " + isDashboardDisplayed);
		Assert.assertTrue(isDashboardDisplayed, "User was not navigated to the dashboard.");
	}

	@And("the dashboard header should be displayed")
	public void the_dashboard_header_should_be_displayed() {
		String headerText = dashboardPage.getDashboardHeaderText();

		logger.info("Dashboard header text found: " + headerText);
		Assert.assertEquals(headerText, "Dashboard", "Dashboard header text did not match.");
	}

	// ================= LOGOUT =================

	@And("user logs out from the application")
	public void user_logs_out_from_the_application() {
		logger.info("Logging out from the application.");
		loginPage = dashboardPage.logout();
	}

	@Then("user should be navigated back to the login page")
	public void user_should_be_navigated_back_to_the_login_page() {
		boolean isDisplayed = loginPage.isLoginPageDisplayed();

		logger.info("Verifying user returned to login page: " + isDisplayed);
		Assert.assertTrue(isDisplayed, "User was not navigated back to the login page after logout.");
	}
}