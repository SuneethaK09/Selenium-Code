package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementException {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		driver.findElement(By.id("input-email")).sendKeys("sunitha@gmail.com");
//		driver.findElement(By.name("password1")).sendKeys("sunitha123"); --> throws NoSuchElementException. 
		/*
		 * NoSuchElementException will cause the program to get terminated if the given element is not found. Element is not found because of the incorrect locator.
		 * In order to proceed further, we need to handle the exception using a try catch block. 
		 * If the element is not found, it will handle the exception and shows the exception details and then it will execute the next lines of code.
		 */

		try {
			driver.findElement(By.name("password1")).sendKeys("sunitha123");
		} catch (NoSuchElementException e) {
			System.out.println("Element not found");
			e.printStackTrace();
		}

		String pageTitle = driver.getTitle();
		System.out.println(pageTitle);

	}

}
