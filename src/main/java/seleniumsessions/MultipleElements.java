package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElements {

	static WebDriver driver;

	public static void main(String[] args) {
		
		/*
		 FindElements() returns a list of WebElements.
		 It is used to find multiple elements which are having a common attribute/property
		 We cannot perform sendKeys() or click() directly on findElements 
		 */

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
//		driver.get("https://amazon.in");
		
		//1. with tagName img
//		By tagName = By.tagName("img");
//		driver.get("https://amazon.in");
//		List<WebElement> imgList = getElements(tagName);
//		int imgCount = imgList.size();
//		System.out.println("Total number of images on page: " + imgCount);

		//2. with tagName a
//		List<WebElement> linksList = driver.findElements(By.tagName("a"));
//		int linksCount = linksList.size();
//		System.out.println("Total number of links on page: " + linksCount);
//
//		// print the text of each link: iterate the list: using for loop:
//		// (i)index for loop:
//
//		for (int i = 0; i < linksCount; i++) {
//			String linkText = linksList.get(i).getText();
//			if (linkText.length() != 0) {
//				System.out.println(linkText);
//			}
//
//		}
		
//		//(ii) print the text of each link: iterate the list: using for each loop:
//		By tagName = By.tagName("a");
//		List<WebElement> tagList = getElements(tagName);
//				
//		for(WebElement e: tagList) {
//			String text = e.getText();
//			System.out.println(text);
//		}
		
		By tagName = By.tagName("a");
		List<String> eleLinkText = getElementsTextList(tagName);
		System.out.println(eleLinkText);

	}
	
	public static List<String> getElementsTextList(By locator) {
		List<WebElement> eleList = getElements(locator);
		List<String> eleText = new ArrayList();
		for(WebElement e: eleList) {
			String text = e.getText();
			if(text.length()!=0) {
			eleText.add(text);
			}
	}
		return eleText;
}
	
	
	
	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

}
