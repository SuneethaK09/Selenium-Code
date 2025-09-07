package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BigBasketAssignment {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");

		By eleLevel1 = By.xpath("(//div/span[text()='Category'])[2]");
		driver.findElement(eleLevel1).click();
		Thread.sleep(1000);

		By menuLeve1 = By.xpath("///div/nav/ul/li[@role='none']");
		List<WebElement> menuLevel1ItemList = driver.findElements(menuLeve1);
		By menuItem = By.xpath("//div/nav/ul/li/a");
		List<WebElement> menuItemList = driver.findElements(menuItem);

		int menuLevel1ItemCount = menuLevel1ItemList.size();
		System.out.println(menuLevel1ItemList);
		int menuItemCount = menuItemList.size();
		System.out.println(menuItemCount);

		for (int i = 1; i < menuLevel1ItemCount; i++) {
			Actions action = new Actions(driver);
			action.moveToElement(menuItemList.get(i)).perform();
			Thread.sleep(2000);
			List<String> text = new ArrayList();

			for (int j = 1; j < menuItemCount; j++) {
				action = new Actions(driver);
				action.moveToElement(menuItemList.get(j)).perform();
				
//				if (menu1ItemText.length() != 0) {
//					text.add(menu1ItemText);
//				}

				for (int k = 1; k < menuItemCount; k++) {
					action = new Actions(driver);
					action.moveToElement(menuItemList.get(k)).perform();
//					if (menu2ItemText.length() != 0) {
//						text.add(menu2ItemText);
//				}

				}

				System.out.println(text);
			}

//		int count = menuItemCount.size();
//		System.out.println(count);
//		for(WebElement e: menuItemCount) {
//			String menuItemText = e.getText();
//			if(menuItemText.length()!=0) {
//			System.out.println(menuItemText);
//			}
//		}

		}

	}

}
