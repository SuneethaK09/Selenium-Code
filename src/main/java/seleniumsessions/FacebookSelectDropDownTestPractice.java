package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FacebookSelectDropDownTestPractice {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();

		driver.get("https://www.facebook.com");
		Thread.sleep(4000);

//		By crtAcctBtn = By.xpath("//div/a[@role='button'][@data-testid ='open-registration-form-button']");
//
//		WebElement createAccBtn = driver.findElement(crtAcctBtn);
//		createAccBtn.click();
//
//		By date = By.xpath("//select[@id='day'][@name='birthday_day']");
//		By month = By.cssSelector("select#month[name='birthday_month']");
//		By year = By.cssSelector("select#year[name='birthday_year']");
//
//		WebElement birthDate = driver.findElement(date);
//		WebElement birthMonth = driver.findElement(month);
//		WebElement birthYear = driver.findElement(year);
//
//		Select selectDate = new Select(birthDate);
//		selectDate.selectByIndex(8);
//
//		Select selectMonth = new Select(birthMonth);
//		selectMonth.selectByVisibleText("Feb");
//
//		Select selectYear = new Select(birthYear);
//		selectYear.selectByValue("1995");
//
//		Select DateOptions = new Select(birthDate);
//		List<WebElement> Date_Options = DateOptions.getOptions();
//		int DateOptionsCount = Date_Options.size();
//		System.out.println("Number of options for Date is: " + DateOptionsCount);
//
//		List<String> dateList = new ArrayList();
//		for (WebElement e : Date_Options) {
//			String dateText = e.getText();
//		System.out.println(dateText);  //
//			dateList.add(dateText);
//		}
//		System.out.println(dateList);

		By crtAcctBtn = By.xpath("//div/a[@role='button'][@data-testid ='open-registration-form-button']");
		doClick(crtAcctBtn);

		By date = By.xpath("//select[@id='day'][@name='birthday_day']");
		selectDropdownById(date, 1);

		By month = By.cssSelector("select#month[name='birthday_month']");
		selectDropdownByText(month, "Jan");

		By year = By.cssSelector("select#year[name='birthday_year']");
		selectDropdownByValue(year, "2000");

		int dateOptionsCount = getDropdownOptionsCount(date);
		System.out.println("Number of options available in Date Dropdown: " + dateOptionsCount);

		int monthOptionsCount = getDropdownOptionsCount(month);
		System.out.println("Number of options available in Month Dropdown: " + monthOptionsCount);

		int yearOptionsCount = getDropdownOptionsCount(year);
		System.out.println("Number of options available in Year Dropdown: " + yearOptionsCount);

		List<String> dateOptionsText = getDropdownOptionsText(date);
		System.out.println(dateOptionsText);

		List<String> monthOptionsText = getDropdownOptionsText(month);
		System.out.println(monthOptionsText);

		List<String> yearOptionsText = getDropdownOptionsText(year);
		System.out.println(yearOptionsText);

	}

	public static List<String> getDropdownOptionsText(By locator) {
		Select select = new Select(getElement(locator));
		List<WebElement> eleOptions = select.getOptions();
		int eleOptionsCount = eleOptions.size();

		List<String> optText = new ArrayList();
		for (WebElement e : eleOptions) {
			String text = e.getText();
			optText.add(text);
		}
		System.out.println("====Text of options available in Dropdown====");
		return optText;
	}

	public static int getDropdownOptionsCount(By locator) {
		Select select = new Select(getElement(locator));
		List<WebElement> eleOptions = select.getOptions();
		int eleOptionsCount = eleOptions.size();
		System.out.println("====Number of options available in Dropdown====");
		return eleOptionsCount;
	}

	public static void selectDropdownById(By locator, int index) {
		Select select = new Select(getElement(locator));
		select.selectByIndex(index);
	}

	public static void selectDropdownByText(By locator, String text) {
		Select select = new Select(getElement(locator));
		select.selectByVisibleText(text);
	}

	public static void selectDropdownByValue(By locator, String value) {
		Select select = new Select(getElement(locator));
		select.selectByVisibleText(value);
	}

	public static void doClick(By locator) {
		getElement(locator).click();
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
