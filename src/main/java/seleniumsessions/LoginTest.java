package seleniumsessions;

public class LoginTest {

	public static void main(String[] args) {

		BrowserUtil brwUtil = new BrowserUtil();

		brwUtil.initializeBrowser("Firefox");

		brwUtil.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		String pgtitle = brwUtil.getPageTitle();
		System.out.println("Page title is " + pgtitle);

		VerificationUtil.verifyPageTitle(pgtitle, "Account Login");

		String pgUrl = brwUtil.getPageUrl();
		System.out.println("Page Url is " + pgUrl);
		VerificationUtil.verifyPageUrl(pgUrl, "route=account/login1");

		brwUtil.quitBrowser();

	}

}
