package seleniumsessions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MultipleBrowserHandleAssignment {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		
		driver.get("https://www.orangehrm.com/en/contact-sales");
		Thread.sleep(2000);
		String parentWindowID = driver.getWindowHandle();
		
		
		WebElement fbEle= driver.findElement(By.cssSelector("div img[alt = 'facebook']"));
		WebElement linkEle = driver.findElement(By.cssSelector("div img[alt = 'linkedin']"));
		WebElement ytEle = driver.findElement(By.cssSelector("div img[alt = 'youtube']"));
		
//		Actions action = new Actions(driver);
//		action.scrollToElement(fbEle).click(fbEle).perform();
//		action.sendKeys(Keys.COMMAND).sendKeys(Keys.END).perform();
//		action.moveToElement(fbEle).click(fbEle).build().perform();	
//		System.out.println(driver.getTitle() + " : "+ driver.getCurrentUrl());
		
//		Set<String> handles = driver.getWindowHandles();		
//		Iterator<String> it = handles.iterator();
//		parentWindowID = it.next();
//		System.out.println("Ornage HRM window ID: "  + parentWindowID);
//		System.out.println(driver.getTitle() + " : "+ driver.getCurrentUrl());
//		
//		String fbWindowID = it.next();
//		System.out.println("Facebook window ID: "  + fbWindowID);
//		driver.switchTo().window(fbWindowID);	
//		System.out.println(driver.getTitle() + " : "+ driver.getCurrentUrl());
//		Thread.sleep(2000);
//		driver.close();
//		
//		driver.switchTo().window(parentWindowID);
//		action.scrollToElement(linkEle).click(linkEle).perform();
//		Set<String> handles1 = driver.getWindowHandles();
//		Iterator<String> it1 = handles1.iterator();
//		parentWindowID = it1.next();
//		String linkedWindowID = it1.next();
//		System.out.println("LinkedIn window ID: "  + linkedWindowID);
//		driver.switchTo().window(linkedWindowID);	
//		System.out.println(driver.getTitle() + " : "+ driver.getCurrentUrl());
//		Thread.sleep(2000);
//		driver.close();
//		
//		driver.switchTo().window(parentWindowID);
//		action.scrollToElement(ytEle).click(ytEle).perform();
//		Set<String> handles2 = driver.getWindowHandles();
//		Iterator<String> it2 = handles2.iterator();
//		parentWindowID = it2.next();
//		String ytWindowID = it2.next();
//		System.out.println("YouTube window ID: "  + ytWindowID);
//		driver.switchTo().window(ytWindowID);	
//		System.out.println(driver.getTitle() + " : "+ driver.getTitle());
//		Thread.sleep(2000);
//		driver.close();
//
//		System.out.println(parentWindowID);
		
		
		SerialWindowHandling(By.cssSelector("div img[alt = 'facebook']"));
		SerialWindowHandling(By.cssSelector("div img[alt = 'linkedin']"));
		SerialWindowHandling(By.cssSelector("div img[alt = 'youtube']"));
		

	}
	
	public static void SerialWindowHandling(By locator) throws InterruptedException {
	Actions action = new Actions(driver);
	action.scrollToElement(getElement(locator)).click(getElement(locator)).perform();
	Set<String> handles = driver.getWindowHandles();
	Iterator<String> it = handles.iterator();
	String parentWindowID = it.next();
	System.out.println("Parent window ID: "  + parentWindowID);
	System.out.println(driver.getTitle() + " : "+ driver.getCurrentUrl());
	String childWindowID = it.next();
	System.out.println("Child window ID: "  + childWindowID);
	driver.switchTo().window(childWindowID);	
	System.out.println(driver.getTitle() + " : "+ driver.getCurrentUrl());
	Thread.sleep(2000);
	driver.close();
	
	driver.switchTo().window(parentWindowID);

	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	
}
