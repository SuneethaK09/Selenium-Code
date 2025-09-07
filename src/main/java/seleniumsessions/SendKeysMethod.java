package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysMethod {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		// sendKeys:
		// single value - allowed
		// multiple values -- allowed
		// String, SB, SBF --- allowed
		// null -- not allowed

		// 1. SendKeys with String as Input for different fields
//		String fName = "Sunitha";
//		String lName = "123";
//		String email = "sunitha@gmail.com";
//		
//		driver.findElement(By.id("input-firstname")).sendKeys(fName);
//		driver.findElement(By.id("input-lastname")).sendKeys(lName);
//		driver.findElement(By.name("email")).sendKeys(null); --> throws IllegalArgumentException if null value is provided

		// 2. SendKeys with String, StringBuilder, StringBuffer for different fields
//		String firstName = "Testing";
//		StringBuilder lastName = new StringBuilder("123");
//		StringBuffer emailID = new StringBuffer("test123@gmail.com");
//
//		driver.findElement(By.id("input-firstname")).sendKeys(firstName);
//		driver.findElement(By.id("input-lastname")).sendKeys(lastName);
//		driver.findElement(By.name("email")).sendKeys(emailID); 

		// 3. SendKeys with String, StringBuilder, StringBuffer for same field
		String InitialName = "Selenium";
		String middleName = "Automation";
		String last = "Testing";

		By fName = By.id("input-firstname");
		By lName = By.id("input-lastname");
		driver.findElement(fName).sendKeys(InitialName, " ", middleName, " ", last); // we can pass multiple values using CharSequence...

//		driver.findElement(By.id("input-firstname")).sendKeys(InitialName," ", middleName," ", last, null); --> IllegalArgumentException

		ElementUtil eUtil = new ElementUtil(driver);
		eUtil.doSendKeys(lName, "12345"); // this method allows only one String value as the method is defined to have one String parameter as input
		
	}

}
