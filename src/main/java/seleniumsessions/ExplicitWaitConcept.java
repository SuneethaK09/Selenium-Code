package seleniumsessions;

import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitConcept {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		/*
		 * Explicit wait is not a global wait. It can be applied to a specific element on the page
		 * It can be applied to WebElements, and non WebElements also such as page title, page URL, alerts, pop ups, windows etc
		 * It is carried out by 2 types 
		 * 1. WebDriver wait 
		 * 2. Fluent wait
		 */

		By email = By.id("input-email");
		By password = By.id("input-password");
		By loginBtn = By.cssSelector("div [value='Login']");

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//		WebElement emailEle = wait.until(ExpectedConditions.presenceOfElementLocated(email));
//		emailEle.sendKeys("Sunitha@gmail.com");
//
//		driver.findElement(password).sendKeys("Sunitha@123");
//		driver.findElement(loginBtn).click();
		
//		waitForElementPresence(email, 10).sendKeys("sunitha@gmail.com");
		
		waitForElementVisibility(email, 10).sendKeys("sunitha@gmail.com");
		driver.findElement(password).sendKeys("Sunitha@123");
		driver.findElement(loginBtn).click();
		

	}

	/*
	 * An expectation for checking that an element is present on the DOM of a page.
	 * This does not necessarily mean that the element is visible
	 */
	public static WebElement waitForElementPresence(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));

	}

	/*
	 * An expectation for checking that an element, known to be present on the DOMof a page, is visible. 
	 * Visibility means that the element is not only displayed but also has a height and width that is greater than 0.
	 */
	public static WebElement waitForElementVisibility(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public static WebElement getElemnt(By locator) {
		return driver.findElement(locator);
	}

}
