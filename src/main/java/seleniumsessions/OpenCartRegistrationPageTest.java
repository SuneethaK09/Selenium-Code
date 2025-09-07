package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OpenCartRegistrationPageTest {

	public static void main(String[] args) {

		BrowserUtil brUtil = new BrowserUtil();
		
		WebDriver driver = brUtil.initializeBrowser("chrome");
		
		brUtil.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		String pgTitle = brUtil.getPageTitle();
		System.out.println(pgTitle);
				
		By firstName = By.id("input-firstname");
		By lastName = By.id("input-lastname");
		By eMail = By.id("input-email");
		By telePhone = By.id("input-telephone");
		By psw = By.id("input-password");
		By cnfPsw = By.id("input-confirm");
		
		ElementUtil eleUtil = new ElementUtil(driver);

		eleUtil.doSendKeys(firstName, "Sunitha");
		eleUtil.doSendKeys(lastName, "Kolakaleti");
		eleUtil.doSendKeys(eMail, "Sunitha.kolakaleti@gmail.com");
		eleUtil.doSendKeys(telePhone, "9234567890");
		eleUtil.doSendKeys(psw, "Sunitha@112233");
		eleUtil.doSendKeys(cnfPsw, "Sunitha@112233");
		
		

	}

}
