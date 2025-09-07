package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementCustomSendKeys {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		/*
		 CharSequence... is an Interface extended by 3 child classes
		 (i)Sting, (ii)StringBuilder and (iii) StringBuffer
		 Using CharSequence... , we can provide multiple values of above types in a same field at a time
		 */
		
		//1. SendKeys using CharSequence... with String for same field
//		String InitialName = "Selenium";
//		String middleName = "Automation";
//		String lastName = "Testing";
		
		//2. SendKeys using CharSequence... with String, StringBuilder, StringBuffer for same field
		String InitialName = "Selenium";
		StringBuilder middleName = new StringBuilder("Automation");
		StringBuffer lastName = new StringBuffer("Testing");

		By firstName = By.id("input-firstname");
//		driver.findElement(name).sendKeys(InitialName, " ", middleName, " ", lastName); // we can provide multiple values using CharSequence...

		//3. after creating a method to provide multiple values using CharSequence...
//		doMultipleSendKeys(firstName, InitialName, " ", middleName, " ", lastName );
		
		
		//4. after creating a generic method to provide multiple values using CharSequence...
		ElementUtil eUtil = new ElementUtil(driver);
		eUtil.doMultipleSendKeys(firstName, InitialName, " ", middleName, " ", lastName );
		
	}
	
	
	public static void doMultipleSendKeys(By locator, CharSequence... value) {
		getElement(locator).sendKeys(value);
		
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
