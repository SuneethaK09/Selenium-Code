package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownHandling {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://www.orangehrm.com/en/contact-sales");

		By country = By.xpath("//select[@id='Form_getForm_Country'and @name='Country']");
		By employee = By.id("Form_getForm_NoOfEmployees");
//		WebElement countryEle = driver.findElement(country);

//		Select selectOption = new Select(countryEle);
//		selectOption.selectByIndex(2);
//		selectOption.deselectByVisibleText("Belgium");
//		selectOption.selectByValue("Canada");

		doSelectById(country, 10);
		doSelectByVisibleText(country, "India");
		doSelectByValue(country, "Turkey");

		doSelectById(employee, 4);
		doSelectByVisibleText(employee, "< 10");
		doSelectByValue(employee, "51 - 200");

	}

	public static void doSelectById(By locator, int index) {
		Select select = new Select(getElement(locator));
		select.selectByIndex(index);
	}

	public static void doSelectByVisibleText(By locator, String Text) {
		Select select = new Select(getElement(locator));
		select.selectByVisibleText(Text);
	}

	public static void doSelectByValue(By locator, String value) {
		Select select = new Select(getElement(locator));
		select.selectByValue(value);
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
