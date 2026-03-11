package amazonPackage;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddToCartPage 
{
	WebDriver driver;

    @FindBy(name="email")
    WebElement username;
    
    @FindBy(xpath="//input[@class='a-button-input']")
    WebElement clickonContnue;

    @FindBy(xpath="//input[@id='ap_password']")
    WebElement passwordbox;
    
    @FindBy(xpath="//input[@id='signInSubmit']")
    WebElement clickonSignIn;
    
    @FindBy(xpath="//div[@id='nav-link-accountList']")
    WebElement clickonContnueAccount;
    
    @FindBy(xpath="//span[@class='nav-action-inner']")
    WebElement clickOnSignInButton;
    
    @FindBy(id="twotabsearchtextbox")
    WebElement SearchProduct;
    
    @FindBy(xpath="//button[@id='a-autoid-5-announce']")
    WebElement addToCart;
    
    public void enteringUsername()
    {
    	username.sendKeys("7709525730");
    }

    public void enteringPassword()
    {
    	passwordbox.sendKeys("Indra@2121");
    }

    public void clickonContinueButton()
    {
    	clickonContnue.click();
    }

    public void clickOnSignIn()
    {
    	clickonSignIn.click();
    }

    public void clickOnContinueAccount(WebDriver driver)
    {
    	Actions act=new Actions(driver);
    	act.moveToElement(clickonContnueAccount).perform();
    }

    public void clickOnLoginSignInButton()
    {
    	clickOnSignInButton.click();
    }

    public void seacrhProduct()
    {
    	SearchProduct.sendKeys("Mobiles");
    	SearchProduct.sendKeys(Keys.ENTER);
    }
    
    public void addinToCart()
    {
    	addToCart.click();
    }
    
    public AddToCartPage(WebDriver driver)
    {
    	   PageFactory.initElements(driver, this);
    }

}
