package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementConcept {

	static WebDriver driver;
	
	public static void main(String[] args) {

		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//1:
//		driver.findElement(By.id("input-email")).sendKeys("sunitha1.k@gmail.com");
//		driver.findElement(By.id("input-password")).sendKeys("Sunitha@1");
		
		//2: Storing the result of findElement in a WebElement
//		WebElement emailEle = driver.findElement(By.id("input-email"));
//		WebElement pswEle = driver.findElement(By.id("input-password"));
//		
//		emailEle.sendKeys("sunitha2.k@gmail.com");
//		pswEle.sendKeys("Sunitha@2");
		
		//3: Storing the result of findElement in a WebElement + Creating the By locator:
//		By email = By.id("input-email");
//		By psw = By.id("input-password");
//		
//		WebElement emailEle = driver.findElement(email);
//		WebElement pswEle = driver.findElement(psw);
//		
//		emailEle.sendKeys("Sunitha3.k@gmail.com");
//		pswEle.sendKeys("Sunitha@3");
		
		
		//4: By locator + creating Generic method for findElement:
//		By email = By.id("input-email");
//		By psw = By.id("input-password");
//		
//		getElement(email).sendKeys("Sunitha4.k@gmail.com");
//		getElement(psw).sendKeys("Sunitha4");
		
		//5: By locator + creating Generic method for findElement + Generic method for sendKeys:
		
//		By email = By.id("input-email");
//		By psw = By.id("input-password");
//		
//		doSendKeys(email, "Sunitha5.k@gmail.com");
//		doSendKeys(psw, "Sunitha5");
//		
		//6: By locator, creating ElementUtil class and adding Generic method for findElement + Generic method for sendKeys:
		By email = By.id("input-email");
		By psw = By.id("input-password");
		
		ElementUtil eleUtil = new ElementUtil(driver);
		eleUtil.doSendKeys(email, "Sunitha6.k@gmail.com");
		eleUtil.doSendKeys(psw, "Sunitha6");
		
		
		
		
		
		
		
	}
	
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

	public static void doSendKeys(By locator, String value) {
		getElement(locator).sendKeys(value);
		
	}
	
	
}
