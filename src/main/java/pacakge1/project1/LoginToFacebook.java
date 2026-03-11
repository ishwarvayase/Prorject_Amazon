package pacakge1.project1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class LoginToFacebook
{
   
    WebDriver driver;
    //Step1
 	@FindBy(name="email") WebElement username;
 	@FindBy(name="pass") WebElement password;
 	@FindBy(xpath="//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div") WebElement clickButton;
 	
 	//Step 2
 	public void username1()
 	{
 		username.sendKeys("Ishu123");
 	}
 	public void password()
 	{
 		password.sendKeys("Indra@2121");
 	}
 	
 	public void clickButton()
 	{
 		clickButton.click();
 	}
 	
 	public LoginToFacebook(WebDriver driver)
 	{
 		PageFactory.initElements(driver, this);
 	}
 	
}
