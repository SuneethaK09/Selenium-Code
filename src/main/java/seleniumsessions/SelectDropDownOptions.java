package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownOptions {
	
	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");
		
		By country = By.xpath("//select[@id='Form_getForm_Country'and @name='Country']");
		By employee = By.id("Form_getForm_NoOfEmployees");
		
//		WebElement countryEle = driver.findElement(country);
//		
//		Select select = new Select(countryEle);
//		List<WebElement> optionsList = select.getOptions();
//		int optionsCount = optionsList.size();
//		System.out.println(optionsCount);
//		
//		for (WebElement e: optionsList) {
//			String text = e.getText();
//			System.out.println(text);
//		}

		int countryCount = getDropDownOptionsCount(country);
		System.out.println(countryCount);
		
		int employeeCount = getDropDownOptionsCount(employee);
		System.out.println(employeeCount);
		System.out.println("-------------------------");
		List<String> countryOptions = getDropDownOptionsText(country);
		System.out.println(countryOptions);
		
		System.out.println("-------------------------");
		List<String> employeeOptions = getDropDownOptionsText(employee);
		System.out.println(employeeOptions);
}
	
	public static int getDropDownOptionsCount(By locator) {
		Select select = new Select(getElement(locator));
		return select.getOptions().size();
		
	}
	
	public static List<String> getDropDownOptionsText(By locator) {
		Select select = new Select(getElement(locator));
		List<WebElement> optionsList = select.getOptions();
		int optionsCount = optionsList.size();
		System.out.println("Total number of options : " + optionsCount );
		
		List<String> optionText = new ArrayList();
		for (WebElement e: optionsList) {
			String Text = e.getText();
			optionText.add(Text);
		}
		return optionText;
	}
	
		
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);	
		}
	
	

}
