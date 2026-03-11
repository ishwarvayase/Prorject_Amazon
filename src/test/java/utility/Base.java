package utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class Base extends ListenerLogic
{    
	
	
	@Parameters("browser")
    @BeforeMethod
	public void launch(@Optional ("chrome")String name)
	{
		
		if(name.equals("chrome"))
		{
			 driver=new ChromeDriver();
		}
		if(name.equals("edge"))
		{
			 driver=new EdgeDriver();
		}
		driver.get("https://www.amazon.in/");
		
		//driver.get("https://www.hopscotch.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	/*@AfterMethod
	public void quit()
	{
		driver.quit();
	}*/

}
