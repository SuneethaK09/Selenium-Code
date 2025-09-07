package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttributeConcept {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		String emailClass = driver.findElement(By.id("input-email")).getDomAttribute("class");
		System.out.println(emailClass);
		
		String pswClass = driver.findElement(By.id("input-password")).getDomAttribute("class");
		System.out.println(pswClass);
		
		String forgotPswClass = driver.findElement(By.linkText("Register")).getDomAttribute("class");
		System.out.println(forgotPswClass);
		
		String forgotPswHref = driver.findElement(By.linkText("Register")).getDomAttribute("href");
		System.out.println(forgotPswHref);
		
		
		By returns = By.id("input-email");
		String returnsValue = getElementDOMAttributeValue(returns, "placeholder");
		System.out.println(returnsValue);
		
		String emailtype = driver.findElement(By.id("input-email")).getDomAttribute("type");
		System.out.println(emailtype);
		
		String returnsPropValue = getElementDOMPropertyValue(returns, "innerHTML");
		System.out.println(returnsPropValue);

	}
	
	
	
	public static String getElementDOMAttributeValue(By locator, String attrName) {
		return getElement(locator).getDomAttribute(attrName);
	}
	
	public static String getElementDOMPropertyValue(By locator, String propName) {
		return getElement(locator).getDomAttribute(propName);
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	
	
	

}
