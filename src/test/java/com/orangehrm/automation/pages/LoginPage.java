package com.orangehrm.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * LoginPage --------------------------------------------------------- Page
 * Object representing the OrangeHRM Login screen.
 *
 * Contains locators and reusable actions specific to logging into the
 * application. All low-level Selenium interactions are delegated to BasePage.
 * ---------------------------------------------------------
 */
public class LoginPage extends BasePage {

	// ================= LOCATORS =================

	private final By usernameField = By.name("username");
	private final By passwordField = By.name("password");
	private final By loginButton = By.cssSelector("button[type='submit']");
	private final By errorMessage = By.xpath("//p[@class='oxd-alert-content-text']");
	private final By orangeHrmLogo = By.cssSelector("img[alt='company-branding']");

	// ================= CONSTRUCTOR =================

	/**
	 * Passes the WebDriver instance up to BasePage, which initializes the driver
	 * and explicit WebDriverWait.
	 */
	public LoginPage(WebDriver driver) {
		super(driver);
	}

	// ================= PAGE ACTIONS =================

	/**
	 * Enters the given username into the Username field.
	 */
	public void enterUsername(String username) {
		type(usernameField, username);
	}

	/**
	 * Enters the given password into the Password field.
	 */
	public void enterPassword(String password) {
		type(passwordField, password);
	}

	/**
	 * Clicks the Login button.
	 */
	public void clickLoginButton() {
		click(loginButton);
	}

	/**
	 * Composite method: performs a full login using the given credentials in a
	 * single call, so Step Definitions don't have to chain three separate calls
	 * every time.
	 */
	public void login(String username, String password) {
		enterUsername(username);
		enterPassword(password);
		clickLoginButton();
	}

	/**
	 * Returns the error message text shown for invalid login attempts.
	 */
	public String getErrorMessage() {
		return getText(errorMessage);
	}

	/**
	 * Verifies the Login page has loaded by checking the OrangeHRM logo is visible.
	 */
	public boolean isLoginPageDisplayed() {
		return isDisplayed(orangeHrmLogo);
	}
}
