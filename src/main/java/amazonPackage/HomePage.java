package amazonPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage 
{
	WebDriver driver;

    @FindBy(xpath="//div[@id='nav-link-accountList']")
    WebElement clickonAccountSignIn;

    @FindBy(xpath="//span[@class='nav-action-inner']")
    WebElement clickOnSignInButton;

    

    public void clickonAccountLogin(WebDriver driver)
    {
        Actions act = new Actions(driver);
        act.moveToElement(clickonAccountSignIn).perform();
    }

    public void signInButton()
    {
        clickOnSignInButton.click();
    }
    
    public HomePage(WebDriver driver)
    {
        // 🔥 IMPORTANT
        PageFactory.initElements(driver, this);
    }
}
