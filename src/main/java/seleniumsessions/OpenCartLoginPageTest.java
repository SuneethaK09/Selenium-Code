package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OpenCartLoginPageTest {

	public static void main(String[] args) {

		BrowserUtil brUtil = new BrowserUtil();
		
		WebDriver driver = brUtil.initializeBrowser("chrome");
		
		brUtil.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		String pgTitle = brUtil.getPageTitle();
		
		ElementUtil eleUtil = new ElementUtil(driver);
		
		By email = By.id("input-email");
		By psw = By.id("input-password");
		
		eleUtil.doSendKeys(email, "Sunitha.kolakaleti@gmail.com");
		eleUtil.doSendKeys(psw, "Sunitha@1122");
		
		//brUtil.quitBrowser();
		
		
		
		
		
		
		
		
	}

}
