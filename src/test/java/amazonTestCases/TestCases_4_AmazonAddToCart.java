package amazonTestCases;

import org.testng.annotations.Test;

import amazonPackage.AddToCartPage;
import amazonPackage.SearchPage;
import utility.Base;
import utility.RetryLogic;

public class TestCases_4_AmazonAddToCart extends Base
{
    @Test(retryAnalyzer=RetryLogic.class)
	public void addToCartProduct() 
	{
		
		AddToCartPage addtocart=new AddToCartPage(driver);
		addtocart.clickOnContinueAccount(driver);
		addtocart.clickOnLoginSignInButton();
		addtocart.enteringUsername();
		addtocart.clickonContinueButton();
		addtocart.enteringPassword();
		addtocart.clickOnSignIn();
		addtocart.seacrhProduct();
		addtocart.addinToCart();
	}
}
