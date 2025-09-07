package seleniumsessions;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetRightPanleLinks {

	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By rightPanelLinks = By.xpath("//div//a[@class='list-group-item']");
		
//		List<WebElement> actualRightPanelLinks = driver.findElements(rightPanelLinks);
//		int count = actualRightPanelLinks.size();
//		System.out.println(count);
//		
//		for(WebElement e: actualRightPanelLinks) {
//			String linkText = e.getText();
//			System.out.println(linkText);
//		}
		
		ElementUtil eUtil = new ElementUtil(driver);
		int eleCount = eUtil.getElementsCount(rightPanelLinks);
		System.out.println(eleCount);
		
		List<String> eleText = eUtil.getElementsTextList(rightPanelLinks);
		System.out.println(eleText);
		
		//Checkpoint
		if(eleText.containsAll(Arrays.asList("Login", "My Account", "Order History" ))) {
			System.out.println("All three important links are present in the right panel links section");
		}
		
	}

}
