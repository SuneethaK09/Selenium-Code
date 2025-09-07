package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BigBasketMenuAssignment {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");

		By eleLevel1 = By.xpath("(//div/span[text()='Category'])[2]");
		driver.findElement(eleLevel1).click();
		Thread.sleep(1000);

		// for all menu - (//ul[@role='none'])

		By menuLevel1 = By.xpath("(//ul[@role='none'])[1]//a");
		By menuLevel2 = By.xpath("(//ul[@role='none'])[2]//a");
		By menuLevel3 = By.xpath("(//ul[@role='none'])[3]//a");

		List<WebElement> menuLevel1ele = driver.findElements(menuLevel1);
		List<WebElement> menuLevel2ele = driver.findElements(menuLevel2);
		List<WebElement> menuLevel3ele = driver.findElements(menuLevel3);

		int menuLevel1eleCount = menuLevel1ele.size();
		int menuLevel2eleCount = menuLevel2ele.size();
		int menuLevel3eleCount = menuLevel3ele.size();

		for (int i = 0; i < menuLevel1eleCount; i++) {
			Actions act = new Actions(driver);
			Thread.sleep(2000);
			act.moveToElement(menuLevel1ele.get(i)).perform();
			String text1 = menuLevel1ele.get(i).getText();
			if (text1.length() != 0) {
				System.out.println(text1);
			}

			for (int j = 0; j < menuLevel2eleCount; j++) {
			act = new Actions(driver);
				Thread.sleep(2000);

				act.moveToElement(menuLevel2ele.get(j)).perform();
				String text2 = menuLevel2ele.get(j).getText();
				if (text2.length() != 0) {
					System.out.println(text2);

				}
				
				List<String> text3List = new ArrayList<String>();
				for (int k = 0; k< menuLevel3eleCount; k++) {
					act = new Actions(driver);
					Thread.sleep(2000);
					
					act.moveToElement(menuLevel3ele.get(k)).perform();
					String text3 = menuLevel3ele.get(k).getText();
					if (text3.length() != 0) {
						text3List.add(text3);
					}
					
				}
				System.out.println(text3List);
				
			}

			menuLevel1ele = driver.findElements(menuLevel1);
			menuLevel2ele = driver.findElements(menuLevel2);
			menuLevel3ele = driver.findElements(menuLevel3);
		}
	}

}