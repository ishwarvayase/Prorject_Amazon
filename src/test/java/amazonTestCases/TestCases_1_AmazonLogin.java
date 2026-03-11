package amazonTestCases;


import org.openqa.selenium.WebDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import amazonPackage.HomePage;
import utility.Base;
import utility.ListenerLogic;
import utility.RetryLogic;

@Listeners(ListenerLogic.class)
public class TestCases_1_AmazonLogin extends Base
{
	
	@Test(retryAnalyzer=RetryLogic.class)
	public void loginWithValidCred()
	{
     HomePage homepage=new HomePage(driver);
     homepage.clickonAccountLogin(driver);
     homepage.signInButton();
	}
}
