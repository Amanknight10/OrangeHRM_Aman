package com.orangehrm.automation.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.orangehrm.automation.utilities.ConfigReader;

/**
 * BasePage --------------------------------------------------------- Parent
 * class for all Page Objects.
 *
 * Contains reusable, generic Selenium actions wrapped with EXPLICIT WAITS ONLY
 * (no Thread.sleep, no implicit-wait reliance) so every Page Object interaction
 * is synchronized and reliable.
 * ---------------------------------------------------------
 */
public class BasePage {

	protected WebDriver driver;
	protected WebDriverWait wait;

	/**
	 * Constructor - every Page Object passes its WebDriver instance up to this base
	 * class via super(driver).
	 */
	public BasePage(WebDriver driver) {
		this.driver = driver;
		long explicitWait = Long.parseLong(ConfigReader.getProperties().getProperty("explicit.wait"));
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
	}

	/**
	 * Waits until the element is visible, then clicks it.
	 */
	protected void click(By locator) {
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}

	/**
	 * Waits until the element is visible, clears any existing text, then types the
	 * given value.
	 */
	protected void type(By locator, String text) {
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		element.clear();
		element.sendKeys(text);
	}

	/**
	 * Waits until the element is visible, then returns its visible text.
	 */
	protected String getText(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
	}

	/**
	 * Waits until the element is present and returns whether it is displayed on the
	 * page.
	 */
	protected boolean isDisplayed(By locator) {
		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	/**
	 * Waits until at least one element matching the locator is present, then
	 * returns the full list of matching WebElements. Useful for tables/search
	 * results.
	 */
	protected List<WebElement> getElements(By locator) {
		wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		return driver.findElements(locator);
	}

	/**
	 * Waits until the element is visible before returning it directly - used when a
	 * Page Object needs the raw WebElement for a specialized action (e.g. dropdown
	 * select).
	 */
	protected WebElement waitForVisibility(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	/**
	 * Waits until the given text is no longer present on the page - useful for
	 * waiting on loading spinners/overlays to disappear before the next action.
	 */
	protected void waitForInvisibility(By locator) {
		wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	}

	/**
	 * Returns the current page title - useful for basic navigation/page-load
	 * assertions.
	 */
	protected String getPageTitle() {
		return driver.getTitle();
	}

	/**
	 * Returns the current page URL - useful for verifying navigation between
	 * modules (e.g. Login -> Dashboard).
	 */
	protected String getCurrentUrl() {
		return driver.getCurrentUrl();
	}
}