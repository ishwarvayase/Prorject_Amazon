package pacakge1.project1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class TestCases1_FacebookLogin
{  
	 @Test
		public void withValidCrdentials()
		{
	    	WebDriver driver=new ChromeDriver();
			driver.get("https://www.facebook.com/");
			driver.manage().window().maximize();
			LoginToFacebook login=new LoginToFacebook(driver);
			login.username1();
			login.password();
			login.clickButton();
		}
	
}
