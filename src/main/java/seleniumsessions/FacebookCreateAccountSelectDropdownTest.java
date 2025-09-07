package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FacebookCreateAccountSelectDropdownTest {

	public static void main(String[] args) throws InterruptedException {

		BrowserUtil bUtil = new BrowserUtil();
		WebDriver driver = bUtil.initializeBrowser("chrome");

		bUtil.launchUrl("https://www.facebook.com");
		Thread.sleep(4000);

		ElementUtil eUtil = new ElementUtil(driver);
		By crtAcctBtn = By.xpath("//div/a[@role='button'][@data-testid ='open-registration-form-button']");

		eUtil.doClick(crtAcctBtn);

		By date = By.xpath("//select[@id='day'][@name='birthday_day']");
		By month = By.cssSelector("select#month[name='birthday_month']");
		By year = By.xpath("//select[@id='year'][@name='birthday_year']");

		eUtil.doSelectById(date, 8);
		eUtil.doSelectByVisibleText(month, "Feb");
		eUtil.doSelectByValue(year, "1995");

		int dateCount = eUtil.getDropDownOptionsCount(date);
		System.out.println("Number of options available in Date Dropdown: " + dateCount);

		int monthCount = eUtil.getDropDownOptionsCount(month);
		System.out.println("Number of options available in Month Dropdown: " + monthCount);

		int yearCount = eUtil.getDropDownOptionsCount(year);
		System.out.println("Number of options available in Year Dropdown: " + yearCount);

		List<String> dateOptionsText = eUtil.getDropDownOptionsText(date);
		System.out.println(dateOptionsText);
		List<String> MonthOptionsText = eUtil.getDropDownOptionsText(month);
		System.out.println(MonthOptionsText);
		List<String> yearOptionsText = eUtil.getDropDownOptionsText(year);
		System.out.println(yearOptionsText);

		VerificationUtil.verify(monthCount, 12);
		VerificationUtil.verify(dateCount, 30);

	}

}
