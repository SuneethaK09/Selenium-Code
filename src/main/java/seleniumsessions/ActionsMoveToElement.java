package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMoveToElement {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.spicejet.com/");

//		WebElement level1 = driver.findElement(By.xpath("//div[text()='Add-ons']"));
//		WebElement level2 = driver.findElement(By.xpath("//div[text()='SpiceLock']"));
//		Actions action = new Actions(driver);
//		action.moveToElement(level1).perform();
//		level2.click();

		By menuLevel1 = By.xpath("//div[text()='Add-ons']");
		By menuLevel2 = By.xpath("//div[text()='SpiceLock']");
		twoLevelmenuSubMenuHandling(menuLevel1, menuLevel2);

		Thread.sleep(3000);

//		driver.get("https://corporate.spicejet.com/spicelock.aspx");

	}

	public static void twoLevelmenuSubMenuHandling(By menuLocator, By subMenuLocator) throws InterruptedException {
		Actions action = new Actions(driver);
		action.moveToElement(getElement(menuLocator));
		action.perform();
		Thread.sleep(2000);
		getElement(subMenuLocator).click();

	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
