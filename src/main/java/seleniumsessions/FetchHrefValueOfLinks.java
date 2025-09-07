package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchHrefValueOfLinks {

	static WebDriver driver;

	public static void main(String[] args) {
		
		/*
		 getDOMAttribute() is used to fetch the text of the Attribute of a particular WebElemnt which is present in the DOM
		 getDOMProperty() is used to fetch the text of the WebElement from the Property section (which is not present n Attributes)
		 */

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		List<WebElement> tagName = driver.findElements(By.tagName("a"));
		int count = tagName.size();
//		for(int i=0; i<count; i++) {
//			String hRef = tagName.get(i).getDomAttribute("href");
//			System.out.println(hRef);
//		}
		
		
		for(WebElement e: tagName) {
			String hRef = e.getDomAttribute("href");
			String hRefText = e.getText();
			System.out.println(hRefText+ "::::" + hRef);
		}
		
		
		
		
		
		
		
	}

}
