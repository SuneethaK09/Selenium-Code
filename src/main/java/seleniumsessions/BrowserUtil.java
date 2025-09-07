package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserUtil {

	WebDriver driver;

	public WebDriver initializeBrowser(String browserName) {

		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
			System.out.println("Browser launched is: " + browserName);
			break;
		case "edge":
			driver = new EdgeDriver();
			System.out.println("Browser launched is: " + browserName);
			break;
		case "firefox":
			driver = new FirefoxDriver();
			System.out.println("Browser launched is: " + browserName);
			break;

		default:
			System.out.println("Please provide the correct browser name");
			throw new BrowserException("===Browser name is incorrect or Invalid browser===");
		}
		
		return driver;

	}

	public void launchUrl(String appUrl) {
		if (appUrl.equals(null)) {
			throw new BrowserException("===Url can not be null===");
		}

		if (appUrl.indexOf("http") != 0) {
			throw new BrowserException("===http(s) is missing in the Url===");
		}
		System.out.println("Launching " + appUrl);
		driver.get(appUrl);
	}
	
	
	public String getPageTitle() {
		return driver.getTitle();
	}
	
	public String getPageUrl() {
		return driver.getCurrentUrl();
	}
	
	public void quitBrowser() {
		driver.quit();
	}
	
	public void closeBrowser() {
		driver.close();
	}

}
