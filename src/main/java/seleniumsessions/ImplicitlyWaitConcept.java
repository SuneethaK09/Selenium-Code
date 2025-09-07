package seleniumsessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitlyWaitConcept {

	public static void main(String[] args) {
		
		
	WebDriver driver = new ChromeDriver();	
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		/* Implicitly wait is a method. It is a global wait applied for the entire session until the driver is quit.
		 	If the element is found within the given time, the leftover time will be ignored
		 	If the element is found after the specified time, it will throw NoSuchElementException
		 	Implicitly wait is applicable only for WebElements */
		
		driver.manage().timeouts().implicitlyWait( Duration.ofSeconds(10));
		
		driver.findElement(By.id("input-email")).sendKeys("sunitha@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("Sunitha@123");
		driver.findElement(By.cssSelector("div [value='Login']")).click();
		
		
		
		
		
		

	}

}
