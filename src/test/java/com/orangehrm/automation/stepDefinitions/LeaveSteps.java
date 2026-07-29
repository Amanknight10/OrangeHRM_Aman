package com.orangehrm.automation.stepDefinitions;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import com.orangehrm.automation.pages.DashboardPage;
import com.orangehrm.automation.pages.LeavePage;
import com.orangehrm.automation.utilities.DriverFactory;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LeaveSteps {

	private static final Logger logger = LogManager.getLogger(LeaveSteps.class);

	private DashboardPage dashboardPage;
	private LeavePage leavePage;

	// ================= Navigate to Leave Module =================

	@When("user navigates to the Leave module")
	public void user_navigates_to_the_leave_module() {

		dashboardPage = new DashboardPage(DriverFactory.getDriver());

		logger.info("Navigating to Leave Module");

		leavePage = dashboardPage.navigateToLeaveModule();
	}

	// ================= Apply Leave =================

	@And("user applies for {string} from {string} to {string}")
	public void user_applies_for_leave_from_to(String leaveType, String fromDate, String toDate) {

		logger.info("Applying Leave");

		leavePage.applyLeave(leaveType, fromDate, toDate);
	}

	// ================= Verify Leave Submitted =================

	@Then("the leave should be submitted successfully")
	public void the_leave_should_be_submitted_successfully() {

		logger.info("Verifying Leave Submission");

		Assert.assertTrue(leavePage.isLeaveSubmittedSuccessfully(), "Leave was not submitted successfully.");
	}

	// ================= Open My Leave =================

	@When("user opens the My Leave list")
	public void user_opens_the_my_leave_list() {

		logger.info("Opening My Leave");

		leavePage.openMyLeaveList();
	}

	// ================= Search Leave =================

	@And("user searches for applied leave")
	public void user_searches_for_applied_leave() {

		logger.info("Searching Applied Leave");

		leavePage.searchAppliedLeave();
	}

	// ================= Verify Search Result =================

	@Then("the search results should contain at least one leave record")
	public void the_search_results_should_contain_at_least_one_leave_record() {

		int count = leavePage.getLeaveResultsCount();

		logger.info("Leave Records Found : " + count);

		Assert.assertTrue(count > 0, "No leave record found.");
	}

	// ================= Cancel Leave =================

	@When("user cancels the first leave record")
	public void user_cancels_the_first_leave_record() {

		logger.info("Cancelling First Leave Record");

		leavePage.cancelFirstLeaveRecord();
	}

	// ================= Verify Leave Status =================

	@Then("the first leave record status should be {string}")
	public void the_first_leave_record_status_should_be(String expectedStatus) {

		String actualStatus = leavePage.getFirstLeaveStatus();

		logger.info("Expected Status : " + expectedStatus);
		logger.info("Actual Status   : " + actualStatus);

		Assert.assertEquals(actualStatus, expectedStatus, "Leave status verification failed.");
	}
}