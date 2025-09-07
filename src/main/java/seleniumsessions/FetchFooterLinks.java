package seleniumsessions;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchFooterLinks {

	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By footerLinks = By.xpath("//footer//a");
		
//		List<WebElement> footerSectionLinks = driver.findElements(footerLinks);
//		System.out.println(footerSectionLinks.size());
//		
//		for(WebElement e: footerSectionLinks) {
//			String footerLinkText = e.getText();
//			System.out.println(footerLinkText);
//		}
		
		ElementUtil eUtil = new ElementUtil(driver);
		int fotterLinksCount = eUtil.getElementsCount(footerLinks);
		System.out.println(fotterLinksCount);
		List<String> footerLinksText = eUtil.getElementsTextList(footerLinks);
		System.out.println(footerLinksText);
		
		if(footerLinksText.containsAll(Arrays.asList("About Us","Contact Us"))) {
			System.out.println("Links are present in the Footer");
		}
	}

}
