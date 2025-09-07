package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTextFieldValue {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		driver.findElement(By.id("input-email")).sendKeys("sunitha123@gmail.com");
		String value = driver.findElement(By.id("input-email")).getDomProperty("value");
		System.out.println(value);
		
		
		
		By search = By.className("input-lg");
		driver.findElement(search).sendKeys("laptops");
		String value2 = getElementDOMPropertyValue(search, "value");
		System.out.println(value2);

	}	
	
	public static String getElementDOMPropertyValue(By locator, String propName) {
		return getElement(locator).getDomProperty(propName);
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	

}
