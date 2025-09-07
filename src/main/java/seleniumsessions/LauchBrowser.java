package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LauchBrowser {

	public static void main(String[] args) {

		// 1. Open browser: Chrome
		WebDriver driver = new ChromeDriver();

		// 2. Enter the URL
		driver.get("http://www.google.com");

		// 3. Get the title of the page
		String pageTitle = driver.getTitle();
		System.out.println(pageTitle);

		// 4. validation, checkpoint: act vs expected result
		if (pageTitle.equals("Google")) {
			System.out.println("Page title is correct --- PASS");
		} else {
			System.out.println("Page title is not correct --- FAIL");
		}
		// 5. Close the browser
		driver.quit();

	}

}
