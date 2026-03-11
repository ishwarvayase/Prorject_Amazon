package amazonTestCases;

import org.testng.annotations.Test;

import amazonPackage.LoginPage;
import utility.Base;
import utility.RetryLogic;

public class TestCases_2_AmazonLogin_Logout extends Base 
{
	@Test(retryAnalyzer=RetryLogic.class)
	public void loginwithValidCredential()
	{
		LoginPage loginpage=new LoginPage(driver);
		loginpage.clickonAccountLogin(driver);
		loginpage.loginSignInbutton();
		loginpage.enteringUsername();
		loginpage.clickOnContuneButton();
		loginpage.enteringPassword();
		loginpage.clickOnSignIn();
		loginpage.clickonAccountLogin(driver);
		loginpage.clickOnLogout();
	}

}
