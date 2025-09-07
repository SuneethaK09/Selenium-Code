package seleniumsessions;

import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForTitleAndURL {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://classic.freecrm.com/index.html");

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//		boolean isTitlePresent = wait
//				.until(ExpectedConditions.titleContains("Free CRM software for customer relationship"));
//		System.out.println(isTitlePresent);

//		String title = waitForTitleContains(5, "Free CRM software for customer relationship");
//		System.out.println(title);
		
		String title = waitForTitleIs(5, "Free CRM software for customer relationship management, sales, and support.");
		System.out.println(title);
	}

	public static String waitForTitleContains(int timeout, String fractionTitleValue) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.titleContains(fractionTitleValue));
		} catch (TimeoutException e) {
			System.out.println("Expected title value: " + fractionTitleValue + " is not present in the page title");
		}
		return driver.getTitle();
	}

	public static String waitForTitleIs(int timeout, String exactTitleValue) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.titleContains(exactTitleValue));
		} catch (TimeoutException e) {
			System.out.println("Expected title value " + exactTitleValue + "is not present in the page title");
		}
		return driver.getTitle();

	}
	
	public static String waitForURLContains(int timeout, String fractionURLValue) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.urlContains(fractionURLValue));
		} catch (TimeoutException e) {
			System.out.println("Expected title value: " + fractionURLValue + " is not present in the page title");
		}
		return driver.getCurrentUrl();
	}
	
	public static String waitForURLIs(int timeout, String exactURLValue) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.urlContains(exactURLValue));
		} catch (TimeoutException e) {
			System.out.println("Expected title value: " + exactURLValue + " is not present in the page title");
		}
		return driver.getCurrentUrl();
	}

	

}
