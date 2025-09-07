package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementIsDisabled {

	static WebDriver driver;

	public static void main(String[] args)  {

		driver = new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2016/09/how-to-work-with-disable-textbox-or.html");
		
		/*
		 isEnabled() method is used to check whether the Web element is enabled or not. It returns a boolean value
		 If element is enabled, it will return true
		 If element is disabled, it will return false
		 */
		
		boolean flag  = driver.findElement(By.id("fname")).isEnabled();
		System.out.println(flag);
		
		boolean flag1  = driver.findElement(By.id("passnew")).isEnabled();
		System.out.println(flag1);
		
		
		
	}

}
