package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsContextOrRightClick {
	
	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
		
		By btn = By.xpath("//span[contains(text(),'right click me')]");
		
		
//		Actions action = new Actions(driver);
//		action.contextClick(driver.findElement(btn)).perform();
		
		doContextClick(btn);
		
		List<WebElement> optionsList = driver.findElements(By.cssSelector("ul >li.context-menu-item>span"));
		int optionCount = optionsList.size();
		System.out.println("Number of options: "+optionCount);
		for (WebElement e: optionsList) {
			String optionText = e.getText();
			System.out.println(optionText);
			if (optionText.contains("Paste")) {
				e.click();
				break;
				}
			
		}
		
		
	}
		public static void doContextClick(By locator) {
			Actions action = new Actions(driver);
			action.contextClick(getElement(locator)).perform();
			
		}
		
		public static WebElement getElement(By locator) {
			return driver.findElement(locator);
		}
		

}
