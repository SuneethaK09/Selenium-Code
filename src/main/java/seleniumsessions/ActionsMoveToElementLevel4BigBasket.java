package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMoveToElementLevel4BigBasket {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");
		Thread.sleep(2000);
		
		By eleLevel1 = By.xpath("(//div/span[text()='Category'])[2]");
		By eleLevel2 = By.linkText("Electronics");
		By eleLevel3 = By.linkText("Audio devices");
		By eleLevel4 = By.linkText("Earbuds");
		
//		Actions action = new Actions(driver);
//		driver.findElement(eleLevel1).click();
//		Thread.sleep(1000);
//		action.moveToElement(driver.findElement(eleLevel2)).perform();
//		Thread.sleep(1000);
//		action.moveToElement(driver.findElement(eleLevel3)).perform();
//		Thread.sleep(1000);
//		driver.findElement(eleLevel4).click();	
		
		fourLevelmenuSubMenuHandling(eleLevel1, eleLevel2, eleLevel3, eleLevel4);
		
		
	}
	
	public static void fourLevelmenuSubMenuHandling(By level1Locator, By level2Locator, By Level3Locator, By level4Locator) throws InterruptedException {
		Actions action = new Actions(driver);
		getElement(level1Locator).click();
		Thread.sleep(1000);
		action.moveToElement(getElement(level2Locator)).perform();
		Thread.sleep(1000);
		action.moveToElement(getElement(Level3Locator)).perform();
		Thread.sleep(1000);
		getElement(level4Locator).click();
		
	}

	public static WebElement getElement(By locator){
		return driver.findElement(locator);
	}
}
