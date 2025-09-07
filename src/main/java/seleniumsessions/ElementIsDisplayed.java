package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementIsDisplayed {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

//		boolean flag = driver.findElement(By.id("input-email")).isDisplayed(); // returns boolean true
//		System.out.println(flag);

//		driver.findElement(By.id("input-email11")).isDisplayed(); -- throws NoSuchElementException due to incorrect locator, it will not return a boolean value (false)

//		try {
//			driver.findElement(By.name("password1")).isDisplayed();
//		}
//
//		catch (NoSuchElementException e) {
//			System.out.println("Element not found");
//			e.printStackTrace();
//		}
//
//		String pageTitle = driver.getTitle();
//		System.out.println(pageTitle);

		By email = By.id("input-email");
		By psw = By.name("password1");

		boolean flag = isElementDisplayed(email);
		System.out.println(flag);

		boolean flag1 = isElementDisplayed(psw);
		System.out.println(flag1);

		String pgTtile = driver.getTitle();
		System.out.println(pgTtile);

	}

	public static boolean isElementDisplayed(By locator) {
		try {
			return getElement(locator).isDisplayed();
		} catch (NoSuchElementException e) {
			System.out.println("Element not found: " + locator);
			return false;
		}
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
