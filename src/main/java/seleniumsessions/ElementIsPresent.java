package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementIsPresent {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		By email = By.id("input-email11");
//		List<WebElement> emailEle = driver.findElements(email);
//		
//		int eleCount = emailEle.size();
//		System.out.println(eleCount);
		boolean flag = isElementExit(email);
		System.out.println(flag);

		By forgotpsw = By.linkText("Forgotten Password");
		boolean flag2 = isElementExit(forgotpsw, 2);
		System.out.println(flag2);
	}

	public static boolean isElementExit(By locator) {
		int eleCount = driver.findElements(locator).size();
		if (eleCount == 1) {
			System.out.println("The element " + locator + " is present on the page");
			return true;
		} else {
			System.out.println("The element " + locator + " is not present on the page");
			return false;
		}

	}

	public static boolean isElementExit(By locator, int expectedEleCount) {
		if (driver.findElements(locator).size() == expectedEleCount) {
			System.out.println("The element " + locator + " is present on the page " + expectedEleCount + " times");
			return true;
		} else {
			System.out.println("The element " + locator + "is not present on the page " + expectedEleCount + " times");
			return false;
		}

	}

}
