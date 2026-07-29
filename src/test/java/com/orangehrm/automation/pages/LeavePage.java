package com.orangehrm.automation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * LeavePage --------------------------------------------------------- Page
 * Object representing the OrangeHRM Leave module.
 *
 * Covers: - Applying for leave - Verifying leave submission - Searching applied
 * leave - Cancelling leave - Verifying leave cancellation
 * ---------------------------------------------------------
 */
public class LeavePage extends BasePage {

	// ================= LOCATORS: APPLY LEAVE =================

	private final By applyMenuItem =
	        By.xpath("//span[text()='Apply']/parent::a");
	private final By leaveTypeDropdown = By.xpath("(//div[contains(@class,'oxd-select-text')])[1]");
	private final By leaveTypeOption = By.xpath("//div[@role='listbox']//span[text()='%s']");
	private final By fromDateField =
	        By.xpath("//label[text()='From Date']/ancestor::div[contains(@class,'oxd-input-group')]//input");

	private final By toDateField =
	        By.xpath("//label[text()='To Date']/ancestor::div[contains(@class,'oxd-input-group')]//input");
	private final By applyButton = By.xpath("//button[contains(@class,'oxd-button') and contains(.,'Apply')]");
	private final By successToast = By.xpath("//div[contains(@class,'oxd-toast-content--success')]");

	// ================= LOCATORS: LEAVE LIST / SEARCH =================

	private final By myLeaveMenuItem = By.xpath("//a[contains(@href,'viewMyLeaveList')]");
	private final By searchButton = By.xpath("//button[@type='submit']");
	private final By leaveListTable = By.cssSelector(".oxd-table-body");
	private final By leaveListRows = By.cssSelector(".oxd-table-card");
	private final By leaveStatusCell = By.xpath(".//div[@role='cell'][6]");

	// ================= LOCATORS: CANCEL LEAVE =================

	private final By cancelButton = By.xpath("//button[contains(.,'Cancel')]");
	private final By confirmCancelButton = By.xpath("//button[contains(@class,'oxd-button--label-danger')]");

	// ================= CONSTRUCTOR =================

	public LeavePage(WebDriver driver) {
		super(driver);
	}

	// ================= APPLY LEAVE ACTIONS =================

	/**
	 * Clicks "Apply" in the Leave sidebar sub-menu to open the Apply Leave form.
	 */
	public void openApplyLeaveForm() {

	    waitForVisibility(applyMenuItem);

	    click(applyMenuItem);
	}

	/**
	 * Selects a Leave Type from the custom React dropdown. OrangeHRM does not use a
	 * native <select>, so we click to open the dropdown, then click the matching
	 * option by visible text.
	 */
	public void selectLeaveType(String leaveType) {
		click(leaveTypeDropdown);
		By dynamicOption = By.xpath(String.format("//div[@role='listbox']//span[text()='%s']", leaveType));
		click(dynamicOption);
	}

	/**
	 * Enters the From Date for the leave application. Date format expected:
	 * yyyy-MM-dd (matches OrangeHRM's default input format).
	 */
	public void enterFromDate(String fromDate) {
		type(fromDateField, fromDate);
	}

	/**
	 * Enters the To Date for the leave application.
	 */
	public void enterToDate(String toDate) {
		type(toDateField, toDate);
	}

	/**
	 * Clicks the Apply button to submit the leave request.
	 */
	public void clickApply() {
		click(applyButton);
	}

	/**
	 * Composite method: performs the full Apply Leave flow in a single call for
	 * Step Definitions.
	 */
	public void applyLeave(String leaveType, String fromDate, String toDate) {
		openApplyLeaveForm();
		selectLeaveType(leaveType);
		enterFromDate(fromDate);
		enterToDate(toDate);
		clickApply();
	}

	// ================= VERIFY LEAVE SUBMITTED =================

	/**
	 * Verifies the success toast notification appears after submitting a leave
	 * application.
	 */
	public boolean isLeaveSubmittedSuccessfully() {
		return isDisplayed(successToast);
	}

	// ================= SEARCH APPLIED LEAVE =================

	/**
	 * Navigates to "My Leave" list to search/view applied leaves.
	 */
	public void openMyLeaveList() {
		click(myLeaveMenuItem);
	}

	/**
	 * Clicks the Search button on the leave list filter form (uses
	 * default/pre-filled date range).
	 */
	public void searchAppliedLeave() {
		click(searchButton);
	}

	/**
	 * Returns the number of leave rows currently displayed in the search results
	 * table.
	 */
	public int getLeaveResultsCount() {
		waitForVisibility(leaveListTable);
		List<WebElement> rows = getElements(leaveListRows);
		return rows.size();
	}

	// ================= CANCEL LEAVE =================

	/**
	 * Clicks the Cancel button on the first leave record in the results list, then
	 * confirms cancellation in the popup dialog.
	 */
	public void cancelFirstLeaveRecord() {
		click(cancelButton);
		click(confirmCancelButton);
	}

	// ================= VERIFY LEAVE CANCELLED =================

	/**
	 * Returns the status text of the first leave record's status cell (e.g.
	 * "Cancelled", "Pending Approval").
	 */
	public String getFirstLeaveStatus() {
		WebElement firstRow = getElements(leaveListRows).get(0);
		return firstRow.findElement(leaveStatusCell).getText();
	}
}