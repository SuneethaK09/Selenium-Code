package seleniumsessions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementUtil {

	private WebDriver driver;
	private Actions action;
	public ElementUtil(WebDriver driver) {
		this.driver = driver;
		action = new Actions(driver);
	}

	public WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

	public List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

	public int getElementsCount(By locator) {
		return getElements(locator).size();
	}

	public List<String> getElementsTextList(By locator) {
		List<WebElement> eleList = getElements(locator);
		List<String> eleTextList = new ArrayList<String>();// pc=0,vc=10; []
		for (WebElement e : eleList) {
			String text = e.getText();
			if (text.length() != 0) {
				eleTextList.add(text);
			}
		}
		return eleTextList;
	}

	public boolean isElementExist(By locator) {
		if (getElementsCount(locator) == 1) {
			System.out.println("the element : " + locator + " is present on the page one time");
			return true;
		} else {
			System.out.println("the element : " + locator + " is not present on the page");
			return false;
		}
	}

	public boolean isElementExist(By locator, int expectedEleCount) {
		if (getElementsCount(locator) == expectedEleCount) {
			System.out.println("the element : " + locator + " is present on the page " + expectedEleCount + " times");
			return true;
		} else {
			System.out
					.println("the element : " + locator + " is not present on the page " + expectedEleCount + " times");
			return false;
		}
	}

	public void doSendKeys(By locator, String value) {
		if (value == null) {
			throw new ElementException("===Value cannot be null===");
		}
		getElement(locator).sendKeys(value);

	}

	public void doMultipleSendKeys(By locator, CharSequence... value) {
		getElement(locator).sendKeys(value);

	}

	public void doClick(By locator) {
		getElement(locator).click();

	}

	public String doElementGetText(By locator) {
		return getElement(locator).getText();
	}

	public boolean isElementCheck(By locator) {
		try {
			return getElement(locator).isDisplayed();
		} catch (NoSuchElementException e) {
			throw new ElementException("===ELEMENT NOT FOUND===");
		}
	}

	public boolean isElementDisplayed(By locator) {
		try {
			return getElement(locator).isDisplayed();
		} catch (NoSuchElementException e) {
			System.out.println("Element not displayed on the page: " + locator);
			return false;
		}
	}

	public boolean isElementEnabled(By locator) {
		try {
			return getElement(locator).isEnabled();
		} catch (NoSuchElementException e) {
			System.out.println("Element not enabled: " + locator);
			return false;
		}
	}

	public String getElementDOMAttributeValue(By locator, String attrName) {
		return getElement(locator).getDomAttribute(attrName);
	}

	public String getElementDOMPropertyValue(By locator, String propName) {
		return getElement(locator).getDomProperty(propName);
	}

	// ****************** Select class Utilities******************//

	public void doSelectById(By locator, int index) {
		Select select = new Select(getElement(locator));
		select.selectByIndex(index);
	}

	public void doSelectByVisibleText(By locator, String Text) {
		Select select = new Select(getElement(locator));
		select.selectByVisibleText(Text);
	}

	public void doSelectByValue(By locator, String value) {
		Select select = new Select(getElement(locator));
		select.selectByValue(value);

	}

	public int getDropDownOptionsCount(By locator) {
		Select select = new Select(getElement(locator));
		return select.getOptions().size();

	}

	public List<String> getDropDownOptionsText(By locator) {
		Select select = new Select(getElement(locator));
		List<WebElement> optionsList = select.getOptions();
		int optionsCount = optionsList.size();
		System.out.println("Total number of options : " + optionsCount);

		List<String> optionText = new ArrayList();
		for (WebElement e : optionsList) {
			String Text = e.getText();
			optionText.add(Text);
		}
		return optionText;
	}

	public void selectDropDownValue(By locator, String value) {
		List<WebElement> optionsList = getElements(locator);
		System.out.println(optionsList.size());
		for (WebElement e : optionsList) {
			String text = e.getText();
			if (text.contains(value)) {
				e.click();
				break;
			}
		}
	}
	// ******************Actions Utilities******************//

	private void moveToElement(By locator) {
		action.moveToElement(getElement(locator)).perform();
	}
	
	
	public void twoLevelmenuSubMenuHandling(By menuLocator, By subMenuLocator) throws InterruptedException {
		moveToElement(menuLocator);
		Thread.sleep(2000);
		doClick(subMenuLocator);

	}

	public void threeLevelmenuSubMenuHandling(By menuLocator1, By menuLocator2, By menuLocator3)
			throws InterruptedException {
		moveToElement(menuLocator1);
		Thread.sleep(2000);
		moveToElement(menuLocator2);
		Thread.sleep(2000);
		doClick(menuLocator3);

	}

	public void fourLevelmenuSubMenuHandling(By level1Locator, By level2Locator, By Level3Locator, By level4Locator,
			String actionType) throws InterruptedException {
		if (actionType.contains("click")) {
			doClick(level1Locator);
		} else if (actionType.contains("hover")) {
			moveToElement(level1Locator);
		}
		Thread.sleep(1000);
		moveToElement(level2Locator);
		Thread.sleep(1000);
		moveToElement(Level3Locator);
		Thread.sleep(1000);
		doClick(level4Locator);

	}

	public void doContextClick(By locator) {
		Actions action = new Actions(driver);
		action.contextClick(getElement(locator)).perform();
	}

	
	//******************* Wait Utils *******************//
	
	/*
	 * An expectation for checking that an element is present on the DOM of a page.
	 * This does not necessarily mean that the element is visible
	 */
	public WebElement waitForElementPresence(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));

	}

	/*
	 * An expectation for checking that an element, known to be present on the DOMof a page, is visible. 
	 * Visibility means that the element is not only displayed but also has a height and width that is greater than 0.
	 */
	public WebElement waitForElementVisibility(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	/**
	 * An expectation for checking an element is visible and enabled such that you
	 * can click it.
	 * 
	 * @param locator
	 * @param timeout
	 */
	public void clickElementWhenReady(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}

	public Alert waitForAlert(int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.alertIsPresent());
	}

	public String getAlertText(int timeout) {
		return waitForAlert(timeout).getText();
	}

	public void acceptAlert(int timeout) {
		waitForAlert(timeout).accept();
	}

	public void dismissAlert(int timeout) {
		waitForAlert(timeout).dismiss();
	}

	public void sendKeysInAlert(int timeout, String value) {
		waitForAlert(timeout).sendKeys(value);
	}

	public String waitForTitleContains(String fractionTitleValue, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

		try {
			wait.until(ExpectedConditions.titleContains(fractionTitleValue));
		} catch (TimeoutException e) {
			System.out.println("expected title value : " + fractionTitleValue + " is not present");
		}

		return driver.getTitle();
	}

	public String waitForTitleIs(String expectedTitleValue, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

		try {
			wait.until(ExpectedConditions.titleIs(expectedTitleValue));
		} catch (TimeoutException e) {
			System.out.println("expected title value : " + expectedTitleValue + " is not present");
		}

		return driver.getTitle();
	}

	public String waitForURLContains(String fractionURLValue, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

		try {
			wait.until(ExpectedConditions.urlContains(fractionURLValue));
		} catch (TimeoutException e) {
			System.out.println("expected URL value : " + fractionURLValue + " is not present");
		}

		return driver.getCurrentUrl();
	}

	public String waitForURLIs(String epxectedURLValue, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

		try {
			wait.until(ExpectedConditions.urlToBe(epxectedURLValue));
		} catch (TimeoutException e) {
			System.out.println("expected URL value : " + epxectedURLValue + " is not present");
		}

		return driver.getCurrentUrl();
	}

	public boolean waitForWindow(int expectedNoOfWindows, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			return wait.until(ExpectedConditions.numberOfWindowsToBe(expectedNoOfWindows));
		} catch (TimeoutException e) {
			System.out.println("expected number of windows are correct");
			return false;
		}
	}

	public boolean waitForFrame(By frameLocator, int timeout) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

		try {
			wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameLocator));
			return true;
		} catch (TimeoutException e) {
			System.out.println("frame is not present on the page");
			return false;
		}

	}

	public boolean waitForFrame(int frameIndex, int timeout) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

		try {
			wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameIndex));
			return true;
		} catch (TimeoutException e) {
			System.out.println("frame is not present on the page");
			return false;
		}

	}

	public boolean waitForFrame(String frameNameOrID, int timeout) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

		try {
			wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameNameOrID));
			return true;
		} catch (TimeoutException e) {
			System.out.println("frame is not present on the page");
			return false;
		}

	}
	
	//******************FluentWait Util******************//
	
		public WebElement waitForElementVisibleWithFluentWait(By locator, int timeout, int pollingtime) {
			Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
					.withTimeout(Duration.ofSeconds(timeout))
					.pollingEvery(Duration.ofMillis(pollingtime))
					.ignoring(NoSuchElementException.class)
					.ignoring(StaleElementReferenceException.class)
					.withMessage("=====ELEMENT NOT VISIBLE ON THE PAGE====");
			
			return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		}
		
		
		public WebElement waitForElementPresenceWithFluentWait(By locator, int timeout, int pollingtime) {
			Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
					.withTimeout(Duration.ofSeconds(timeout))
					.pollingEvery(Duration.ofMillis(pollingtime))
					.ignoring(NoSuchElementException.class)
					.ignoring(StaleElementReferenceException.class)
					.withMessage("=====ELEMENT NOT PRESENT ON THE PAGE====");
			
			return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		}
		
		
		
		public void waitForFrameWithFluentWait(By frameLocator, int timeout, int pollingtime) {
			Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
					.withTimeout(Duration.ofSeconds(timeout))
					.pollingEvery(Duration.ofMillis(pollingtime))
					.ignoring(NoSuchFrameException.class)
					.withMessage("=====FRAME NOT VISIBLE ON THE PAGE====");
			
			 wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameLocator));
		}
		
		
		public Alert waitForAlertWithFluentWait(int timeout, int pollingtime) {
			Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
					.withTimeout(Duration.ofSeconds(timeout))
					.pollingEvery(Duration.ofMillis(pollingtime))
					.ignoring(NoAlertPresentException.class)
					.withMessage("=====Alert NOT VISIBLE ON THE PAGE====");
			
			return wait.until(ExpectedConditions.alertIsPresent());
		}
	
}