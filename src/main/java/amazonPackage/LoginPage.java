package amazonPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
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
    
    @FindBy(xpath="//span[text()='Sign Out']")
    WebElement clickOnSignOut;
    
    @FindBy(xpath="//span[@class='nav-action-inner']")
    WebElement clickOnSignInButton;
    

    

    public void clickonAccountLogin(WebDriver driver)
    {
        Actions act = new Actions(driver);
        act.moveToElement(clickonContnueAccount).perform();
    }

    public void enteringUsername()
    {
        username.sendKeys("7709525730");
    }
    public void clickOnContuneButton()
    {
       	clickonContnue.click();
    }
    public void enteringPassword()
    {
      	passwordbox.sendKeys("Indra@2121");
    }
    public void clickOnSignIn()
    {
     	clickonSignIn.click();
    }
    
    public void clickOnLogout()
    {
      	clickOnSignOut.click();
    }
    
    public void loginSignInbutton() 
    {
    	clickOnSignInButton.click();
    }
    
    
    public LoginPage(WebDriver driver)
    {
        // 🔥 IMPORTANT
        PageFactory.initElements(driver, this);
    }

}
