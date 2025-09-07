package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrangeHRMSelectDropDownTest {

	public static void main(String[] args) {

		BrowserUtil bUtil = new BrowserUtil();
		WebDriver driver = bUtil.initializeBrowser("chrome");

		bUtil.launchUrl("https://www.orangehrm.com/en/contact-sales");

		By country = By.xpath("//select[@id='Form_getForm_Country'and @name='Country']");
		By employee = By.id("Form_getForm_NoOfEmployees");

		ElementUtil eUtil = new ElementUtil(driver);
		eUtil.doSelectById(country, 230);
		eUtil.doSelectByVisibleText(employee, "11 - 50");

		int employeeCount = eUtil.getDropDownOptionsCount(employee);
		System.out.println("Total options for Employee dropdown: " + employeeCount);
		
		List<String> employeeDropDownOptionsText = eUtil.getDropDownOptionsText(employee);
		System.out.println(employeeDropDownOptionsText);

		int countryCount = eUtil.getDropDownOptionsCount(country);
		System.out.println("Total options for Country dropdown: " + countryCount);

		List<String> CountryDropDownOptionsText = eUtil.getDropDownOptionsText(country);
		System.out.println(CountryDropDownOptionsText);
		
		eUtil.doSelectByValue(country, "India");
		eUtil.doSelectByVisibleText(employee, "200 - 1,000");
	
	}
	

}
