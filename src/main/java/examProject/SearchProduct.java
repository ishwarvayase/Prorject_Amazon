package examProject;

import static org.testng.Assert.assertEquals;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class SearchProduct
{
    WebDriver driver;
    
	@FindBy(xpath="//a[@class='search search-icon']")  WebElement search;
	@FindBy(xpath="//form[@onsubmit='return false;']/input") WebElement enterProductname;
	@FindBy(xpath="(//h3[text()='Striped Athletic Shoes'])[1]") WebElement clickOnProduct;
	@FindBy(xpath="//span[@class='css-izpffw']") WebElement checkPincode;
	@FindBy(xpath="//input[@class='css-kvtl1n']") WebElement enterPincode;
	@FindBy(xpath="//button[@type='submit']") WebElement checkButton;
	@FindBy(xpath="//button[@class='css-1121kz3']") WebElement addToCartButton;
	@FindBy(xpath="//div[text()='Please select a size']") WebElement errorMessage;
	@FindBy(xpath="//div[@class='css-14v8m7i']")   WebElement dropdown;
	@FindBy(xpath="//span[text()='Euro 30.5 (5-5.5 years)']") WebElement selectDrop;
	@FindBy(xpath="//div[@class='css-10nrz0k']") WebElement clickOnView;
	@FindBy(xpath="(//div[@class='cart-summary-container ']//button)[1]") WebElement proccedToButton;
	@FindBy(name="mobile") WebElement mobileNumber;
	@FindBy(xpath="//button[text()='Continue']") WebElement continueButton;
	
	
	public void searchProduct() 
	{
		search.click();
	}
	
	public void enterProductname() 
	{
		enterProductname.sendKeys("shoe");
		enterProductname.sendKeys(Keys.ENTER);
	}
	
	public void clikingProduct()
	{
		clickOnProduct.click();
	}
	
	public void pincode()
	{
	
		Set<String> window=driver.getWindowHandles();
		Iterator<String> parentchild=window.iterator();
		  String parent=parentchild.next();
		  String child=parentchild.next();
		  driver.switchTo().window(child);
			checkPincode.click();
		
	}
	
	public void enteringPincode()
	{
		enterPincode.sendKeys("560010");
	}
	
	public void clickOnCheckButton()
	{
		checkButton.click();
	}
	
	public void addToCartButton()
	{
		addToCartButton.click();
	}
	
	public void errorMessageHandle() 
	{   
		String act=errorMessage.getText();
	    String exp="Please select a size";
		Assert.assertEquals(act, exp);
	}
	
	public void dropDown()
	{   
		dropdown.click();
	}
	
	public void selectingDropValue()
	{
		selectDrop.click();
	}
	
	public void clickOnViewTab()
	{
		clickOnView.click();
	}
	
	public void proceedCheckoutButton()
	{
		proccedToButton.click();
	}
	public void enteringMobileNumber()
	{
		mobileNumber.sendKeys("9890719775");
	}
	public void clickOnContinueButton()
	{
		continueButton.click();
	}
	public SearchProduct(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
}
