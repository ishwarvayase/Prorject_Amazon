package amazonTestCases;

import org.testng.annotations.Test;

import amazonPackage.SearchPage;
import utility.Base;
import utility.RetryLogic;

public class TestCases_3_AmazonSearch extends Base
{
	@Test(retryAnalyzer=RetryLogic.class)
	public void searchProduct() 
	{
		SearchPage searchpage=new SearchPage(driver);
		searchpage.clickOnContinueAccount(driver);
		searchpage.clickOnLoginSignInButton();
		searchpage.enteringUsername();
		searchpage.clickonContinueButton();
		searchpage.enteringPassword();
		searchpage.clickOnSignIn();
		searchpage.seacrhProduct();
		
	}

}
