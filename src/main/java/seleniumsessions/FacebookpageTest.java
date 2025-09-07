package seleniumsessions;

public class FacebookpageTest {

	public static void main(String[] args) {

		BrowserUtil bUtil = new BrowserUtil();

		bUtil.initializeBrowser("chrome");

		bUtil.launchUrl("https://www.facebook.com/");

		String pgTitle = bUtil.getPageTitle();
		System.out.println("Page tile: " + pgTitle);

		String pgUrl = bUtil.getPageUrl();
		System.out.println("Page Url: " + pgUrl);

		VerificationUtil.verifyPageTitle(pgTitle, "Facebook – log in or sign up");

		VerificationUtil.verifyPageUrl(pgUrl, "facebook");

	}

}
