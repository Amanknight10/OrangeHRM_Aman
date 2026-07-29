package com.orangehrm.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * DashboardPage --------------------------------------------------------- Page
 * Object representing the OrangeHRM Dashboard screen.
 *
 * Responsible for: - Verifying successful login (dashboard header check) -
 * Navigating to other modules via the left sidebar menu - Handling logout via
 * the user-profile dropdown
 * ---------------------------------------------------------
 */
public class DashboardPage extends BasePage {

	// ================= LOCATORS =================

	private final By dashboardHeader = By.xpath("//h6[text()='Dashboard']");
	private final By sideMenu = By.cssSelector(".oxd-sidepanel");
	private final By leaveMenuItem = By.xpath("//span[text()='Leave']");
	private final By userDropdown = By.cssSelector(".oxd-userdropdown-tab");
	private final By logoutLink = By.xpath("//a[text()='Logout']");

	// ================= CONSTRUCTOR =================

	public DashboardPage(WebDriver driver) {
		super(driver);
	}

	// ================= PAGE ACTIONS =================

	/**
	 * Verifies the Dashboard page has loaded by checking the "Dashboard" header
	 * text is visible.
	 */
	public boolean isDashboardDisplayed() {
		return isDisplayed(dashboardHeader);
	}

	/**
	 * Returns the Dashboard header text - used for exact-text assertions in Step
	 * Definitions.
	 */
	public String getDashboardHeaderText() {
		return getText(dashboardHeader);
	}

	/**
	 * Waits for the left sidebar menu to be visible, then clicks the "Leave" menu
	 * item to navigate into the Leave module.
	 */
	public LeavePage navigateToLeaveModule() {
		waitForVisibility(sideMenu);
		click(leaveMenuItem);
		return new LeavePage(driver);
	}

	/**
	 * Opens the user-profile dropdown (top-right corner) and clicks Logout,
	 * returning the user to the Login page.
	 */
	public LoginPage logout() {
		click(userDropdown);
		click(logoutLink);
		return new LoginPage(driver);
	}
}