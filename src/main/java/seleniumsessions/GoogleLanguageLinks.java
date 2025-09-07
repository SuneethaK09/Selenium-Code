package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleLanguageLinks {

	static WebDriver driver;
	public static void main(String[] args) {

		driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		By langlinks = By.xpath("//div[@id='SIvCob']/a");
//		List<WebElement> langList = driver.findElements(langlinks);
//		System.out.println(langList.size());
//		
//		for(WebElement e: langList) {
//			String langText = e.getText();
//			System.out.println(langText);
//		}
		
		ElementUtil eUtil = new ElementUtil(driver);
		int langLinkCount = eUtil.getElementsCount(langlinks);
		System.out.println(langLinkCount);
		
		List<String> langLinkText = eUtil.getElementsTextList(langlinks);
		System.out.println(langLinkText);
	}

}
