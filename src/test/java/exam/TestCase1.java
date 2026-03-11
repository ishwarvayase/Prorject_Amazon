package exam;

import org.testng.annotations.Test;

import examProject.SearchProduct;
import utility.Base;

public class TestCase1 extends Base
{
    @Test
	public  void loginwithValidCred()
	{
    	SearchProduct searchproduct=new SearchProduct(driver);
    	searchproduct.searchProduct();
    	searchproduct.enterProductname();
    	searchproduct.clikingProduct();
    	searchproduct.pincode();
    	searchproduct.enteringPincode();
    	searchproduct.clickOnCheckButton();
    	searchproduct.addToCartButton();
    	searchproduct.errorMessageHandle();
    	searchproduct.dropDown();
    	searchproduct.selectingDropValue();
    	searchproduct.addToCartButton();
    	searchproduct.clickOnViewTab();
    	searchproduct.proceedCheckoutButton();
    	searchproduct.enteringMobileNumber();
    	searchproduct.clickOnContinueButton();
	}
    

}
