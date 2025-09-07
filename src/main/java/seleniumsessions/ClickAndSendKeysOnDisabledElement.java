package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickAndSendKeysOnDisabledElement {

	static WebDriver driver;

	public static void main(String[] args)  {

		driver = new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2016/09/how-to-work-with-disable-textbox-or.html");
		
		/*
		 If a WebElement is disabled and if we perform sendKeys() on that element, it will throw ElementNotInteractableException: element not interactable.
		 disabled element -- sendKeys() --> ElementNotInteractableException
		 But if we perform click() on the disabled element, it will not throw any exception (also, no action will be performed)
		 disabled element -- click() --> no exception
		 */
		
		
//		driver.findElement(By.id("passnew")).sendKeys("testing123"); -- throws ElementNotInteractableException: element not interactable
		driver.findElement(By.id("passnew")).click();

	}

}
