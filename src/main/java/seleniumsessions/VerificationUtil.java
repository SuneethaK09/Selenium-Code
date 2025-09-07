package seleniumsessions;

public class VerificationUtil {

	public static boolean verifyPageTitle(String actualValue, String expectedValue) {
		if (actualValue.equals(expectedValue)) {
			System.out.println("Actual value " + actualValue + " is equal to " + expectedValue);
			System.out.println("Result of Page Title Test : passed");
			return true;
		}

		else {
			System.out.println("Actual value " + actualValue + " is not equal to " + expectedValue);
			System.out.println("Result of Page Title Test : Failed");
			return false;
		}
	}

	
	public static boolean verify(int actualValue, int expectedValue) {
		if (actualValue==(expectedValue)) {
			System.out.println("Actual value " + actualValue + " is equal to " + expectedValue);
			System.out.println("Result of Page Title Test : passed");
			return true;
		}

		else {
			System.out.println("Actual value " + actualValue + " is not equal to " + expectedValue);
			System.out.println("Result of Page Title Test : Failed");
			return false;
		}
	}
	
	
	public static boolean verifyPageUrl(String pageUrl, String fractionValue) {
		if (pageUrl.contains(fractionValue)) {
			System.out.println(fractionValue + " is present in the " + pageUrl);
			System.out.println("Result of Page Url Test : Passed");
			return true;
		}

		else {
			System.out.println(fractionValue + " is present in the " + pageUrl);
			System.out.println("Result of Page Url Test : Failed");
			return false;
		}

	}

}
